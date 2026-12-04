import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Raytracer extends JPanel {
    private static final double MIN_REFLECTION_CONTRIBUTION = 1.0 / 255.0;
    private static final int MAX_REFLECTION_BOUNCES = 64;
    private static final double GROUND_HEIGHT = -1.4;
    private final java.util.List<Sphere> spheres = new java.util.ArrayList<>();
    private static Point3d cameraPosition = new Point3d(0, 0, 0);
    private static Point3d lightPosition = new Point3d(-2, 3, 4);
    private static double viewportWidth = 2.8;
    private static double viewportHeight = 2.1;
    private static int windowWidth = 1000;
    private static int windowHeight = 800;
    private Color backgroundColor = Color.BLACK;
    private int samplesPerPixel = 40;
    private BufferedImage displayImage;
    private SwingWorker<Void, RenderedRow> renderWorker;
    private int renderGeneration;

    public Raytracer(String theme) {
        this(theme, windowWidth, windowHeight, 4);
    }

    public Raytracer(String theme, int width, int height, int samplesPerPixel) {
        windowWidth = width;
        windowHeight = height;
        this.samplesPerPixel = Math.max(1, samplesPerPixel);
        if (theme != null && theme.toLowerCase().startsWith("light")) {
            backgroundColor = new Color(220, 230, 240);
        }

        spheres.add(new Sphere(new Point3d(-2.0, -0.3, 5.5), 1.1, new Color(220, 72, 82), 0.04));
        spheres.add(new Sphere(new Point3d(0.0, -0.2, 6.0), 1.2, new Color(42, 178, 160), 0.04));
        spheres.add(new Sphere(new Point3d(2.2, -0.4, 5.3), 1.0, new Color(245, 169, 62), 0.04));
        spheres.add(new Sphere(new Point3d(-6.8, -0.85, 9.0), 0.55, new Color(126, 104, 198), 0.04));
        spheres.add(new Sphere(new Point3d(6.8, -0.85, 9.0), 0.55, new Color(70, 133, 210), 0.04));
        spheres.add(new Sphere(new Point3d(0.0, -0.95, 4.2), 0.45, new Color(238, 205, 157), 0.04));
    }

    public Color traceRay(Point3d O, Point3d D) {
        return traceRay(O, D, 0, 1.0);
    }

    private Color traceRay(Point3d O, Point3d D, int depth, double contribution) {
        double closest_t = Double.MAX_VALUE;
        Sphere closest_sphere = null;
        Point3d rayDirection = D.normalize();

        for (Sphere sphere : spheres) {
            double t = intersectRaySphere(O, rayDirection, sphere);
            if (t > 0 && t < closest_t) {
                closest_t = t;
                closest_sphere = sphere;
            }
        }

        double groundDistance = intersectGround(O, rayDirection);
        boolean hitGround = groundDistance > 0 && groundDistance < closest_t;
        if (hitGround) {
            closest_t = groundDistance;
        } else if (closest_sphere == null) {
            return backgroundForDirection(rayDirection);
        }

        Point3d hitPoint = O.add(rayDirection.scale(closest_t));
        Point3d normal = hitGround
                ? new Point3d(0, 1, 0)
                : hitPoint.subtract(closest_sphere.getCenter()).normalize();
        double reflectivity = hitGround ? 0.16
                : Math.max(0.0, Math.min(1.0, closest_sphere.getReflectivity()));
        double cosTheta = Math.max(0.0, -rayDirection.dot(normal));
        double fresnel = reflectivity + (1.0 - reflectivity) * Math.pow(1.0 - cosTheta, 5);

        Point3d toLight = lightPosition.subtract(hitPoint);
        double distanceToLight = Math.sqrt(toLight.dot(toLight));
        Point3d lightDirection = toLight.normalize();
        Point3d viewDirection = rayDirection.scale(-1);

        double lightVisibility = lightVisibility(hitPoint, lightDirection, distanceToLight);
        double diffuse = Math.max(0.0, normal.dot(lightDirection)) * lightVisibility;
        double specular = 0.0;

        if (lightVisibility > 0.0) {
            Point3d reflected = reflect(lightDirection.scale(-1), normal);
            specular = Math.pow(Math.max(0.0, reflected.dot(viewDirection)), 48)
                    * fresnel * lightVisibility;
        }

        double diffuseBrightness = (0.2 + diffuse * 0.85) * (1.0 - fresnel);

        Color base = hitGround ? groundColor(hitPoint)
                : closest_sphere.getColor();
        int red = clamp((int) (base.getRed() * diffuseBrightness + 255 * specular));
        int green = clamp((int) (base.getGreen() * diffuseBrightness + 255 * specular));
        int blue = clamp((int) (base.getBlue() * diffuseBrightness + 255 * specular));

        double reflectionContribution = contribution * fresnel;
        if (depth < MAX_REFLECTION_BOUNCES
                && reflectionContribution >= MIN_REFLECTION_CONTRIBUTION) {
            Point3d reflectedDirection = reflect(rayDirection, normal).normalize();
            Point3d reflectedOrigin = hitPoint.add(normal.scale(0.001));
            Color reflected = traceRay(reflectedOrigin, reflectedDirection, depth + 1, reflectionContribution);

            red = clamp((int) (red + reflected.getRed() * fresnel));
            green = clamp((int) (green + reflected.getGreen() * fresnel));
            blue = clamp((int) (blue + reflected.getBlue() * fresnel));
        }

        return new Color(red, green, blue);
    }

    private double lightVisibility(Point3d hitPoint, Point3d lightDirection, double maxDistance) {
        Point3d shadowOrigin = hitPoint.add(lightDirection.scale(0.001));

        if (samplesPerPixel < 9) {
            return rayHitsSphereBefore(shadowOrigin, lightDirection, maxDistance) ? 0.0 : 1.0;
        }

        int visibleSamples = 0;
        double[] offsetsX = {-0.12, 0.12, -0.12, 0.12};
        double[] offsetsY = {-0.12, -0.12, 0.12, 0.12};
        for (int i = 0; i < offsetsX.length; i++) {
            Point3d sampledLight = lightPosition.add(new Point3d(offsetsX[i], offsetsY[i], 0));
            Point3d toSample = sampledLight.subtract(shadowOrigin);
            double distance = toSample.length();
            if (!rayHitsSphereBefore(shadowOrigin, toSample.normalize(), distance)) {
                visibleSamples++;
            }
        }
        return visibleSamples / (double) offsetsX.length;
    }

    private boolean rayHitsSphereBefore(Point3d origin, Point3d direction, double maxDistance) {
        for (Sphere sphere : spheres) {
            double t = intersectRaySphere(origin, direction, sphere);
            if (t > 0 && t < maxDistance) {
                return true;
            }
        }
        double groundDistance = intersectGround(origin, direction);
        if (groundDistance > 0 && groundDistance < maxDistance) {
            return true;
        }
        return false;
    }

    private double intersectGround(Point3d origin, Point3d direction) {
        if (direction.getY() >= -1e-8) {
            return Double.MAX_VALUE;
        }
        double distance = (GROUND_HEIGHT - origin.getY()) / direction.getY();
        return distance > 0 ? distance : Double.MAX_VALUE;
    }

    private Color groundColor(Point3d point) {
        int tileX = (int) Math.floor(point.getX() / 0.8);
        int tileZ = (int) Math.floor(point.getZ() / 0.8);
        boolean lightTile = (tileX + tileZ) % 2 == 0;
        return lightTile ? new Color(58, 68, 86) : new Color(34, 43, 59);
    }

    private Color backgroundForDirection(Point3d direction) {
        boolean lightTheme = backgroundColor.getRed() > 128;
        Color horizon = lightTheme ? new Color(225, 235, 244) : new Color(48, 69, 101);
        Color zenith = lightTheme ? new Color(139, 177, 211) : new Color(10, 18, 37);
        double blend = Math.max(0.0, Math.min(1.0, direction.getY() * 0.5 + 0.5));
        return new Color(
                (int) (horizon.getRed() * (1.0 - blend) + zenith.getRed() * blend),
                (int) (horizon.getGreen() * (1.0 - blend) + zenith.getGreen() * blend),
                (int) (horizon.getBlue() * (1.0 - blend) + zenith.getBlue() * blend));
    }

    private Point3d reflect(Point3d incoming, Point3d normal) {
        return incoming.subtract(normal.scale(2.0 * normal.dot(incoming)));
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }

    public double intersectRaySphere(Point3d o, Point3d d, Sphere sphere) {
        double r = sphere.getRadius();
        Point3d c = sphere.getCenter();

        double a = d.getX() * d.getX() + d.getY() * d.getY() + d.getZ() * d.getZ();
        if (a == 0) return Double.MAX_VALUE;

        double b = 2 * (d.getX() * (o.getX() - c.getX()) + d.getY() * (o.getY() - c.getY()) + d.getZ() * (o.getZ() - c.getZ()));
        double c_val = (o.getX() - c.getX()) * (o.getX() - c.getX()) + (o.getY() - c.getY()) * (o.getY() - c.getY()) + (o.getZ() - c.getZ()) * (o.getZ() - c.getZ()) - r * r;

        double discriminant = b * b - 4 * a * c_val;
        if (discriminant < 0) return Double.MAX_VALUE;

        double t1 = (-b - Math.sqrt(discriminant)) / (2 * a);
        double t2 = (-b + Math.sqrt(discriminant)) / (2 * a);

        if (t1 > 0 && t2 > 0) return Math.min(t1, t2);
        if (t1 > 0) return t1;
        if (t2 > 0) return t2;
        return Double.MAX_VALUE;
    }

    public Point3d canvasToViewport(int x, int y, int canvasWidth, int canvasHeight, double viewportWidth, double viewportHeight) {
        return canvasToViewport((double) x, (double) y, canvasWidth, canvasHeight, viewportWidth, viewportHeight);
    }

    private Point3d canvasToViewport(double x, double y, int canvasWidth, int canvasHeight, double viewportWidth, double viewportHeight) {
        double viewportX = (x - canvasWidth / 2.0) * (viewportWidth / canvasWidth);
        double viewportY = -(y - canvasHeight / 2.0) * (viewportHeight / canvasHeight);
        return new Point3d(viewportX, viewportY, 1);
    }

    public BufferedImage renderImage(int width, int height) {
        BufferedImage canvas = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int y = 0; y < height; y++) {
            canvas.setRGB(0, y, width, 1, renderRow(width, height, y), 0, width);
        }
        return canvas;
    }

    private int[] renderRow(int width, int height, int y) {
        int[] pixels = new int[width];
        int gridSize = (int) Math.sqrt(samplesPerPixel);

        for (int x = 0; x < width; x++) {
            long red = 0;
            long green = 0;
            long blue = 0;

            for (int sampleY = 0; sampleY < gridSize; sampleY++) {
                for (int sampleX = 0; sampleX < gridSize; sampleX++) {
                    double subX = x + (sampleX + 0.5) / gridSize;
                    double subY = y + (sampleY + 0.5) / gridSize;
                    Point3d direction = canvasToViewport(subX, subY, width, height, viewportWidth, viewportHeight);
                    Color sample = traceRay(cameraPosition, direction);
                    red += sample.getRed();
                    green += sample.getGreen();
                    blue += sample.getBlue();
                }
            }

            int count = gridSize * gridSize;
            pixels[x] = new Color(
                    clamp((int) (red / count)),
                    clamp((int) (green / count)),
                    clamp((int) (blue / count))).getRGB();
        }
        return pixels;
    }

    private void startRender(int width, int height) {
        if (renderWorker != null) {
            renderWorker.cancel(true);
        }

        int generation = ++renderGeneration;
        displayImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = displayImage.createGraphics();
        graphics.setColor(backgroundColor);
        graphics.fillRect(0, 0, width, height);
        graphics.dispose();

        renderWorker = new SwingWorker<Void, RenderedRow>() {
            @Override
            protected Void doInBackground() {
                for (int y = 0; y < height && !isCancelled(); y++) {
                    publish(new RenderedRow(y, renderRow(width, height, y)));
                }
                return null;
            }

            @Override
            protected void process(java.util.List<RenderedRow> rows) {
                if (generation != renderGeneration) {
                    return;
                }
                for (RenderedRow row : rows) {
                    displayImage.setRGB(0, row.y, width, 1, row.pixels, 0, width);
                    repaint(0, row.y, width, 1);
                }
            }
        };
        renderWorker.execute();
    }

    private static class RenderedRow {
        private final int y;
        private final int[] pixels;

        private RenderedRow(int y, int[] pixels) {
            this.y = y;
            this.pixels = pixels;
        }
    }

    public void exportImage(Component parent) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Export Raytracer Image");
        chooser.setSelectedFile(new File("raytracer-render.png"));

        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".png")) {
            file = new File(file.getAbsolutePath() + ".png");
        }

        int width = Math.max(getWidth(), windowWidth);
        int height = Math.max(getHeight(), windowHeight);
        BufferedImage image = renderImage(width, height);

        try {
            if (ImageIO.write(image, "png", file)) {
                JOptionPane.showMessageDialog(parent,
                        "Image exported successfully:\n" + file.getAbsolutePath(),
                        "Export Complete", JOptionPane.INFORMATION_MESSAGE);
            } else {
                throw new IllegalStateException("PNG encoder is unavailable");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(parent,
                    "Could not export image:\n" + ex.getMessage(),
                    "Export Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) return;

        if (displayImage == null || displayImage.getWidth() != width || displayImage.getHeight() != height) {
            startRender(width, height);
        }
        g.drawImage(displayImage, 0, 0, null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SettingsDialog settingsDialog = new SettingsDialog();
            settingsDialog.setVisible(true);

            if (settingsDialog.isConfirmed()) {
                int renderWidth = settingsDialog.getRenderWidth();
                int renderHeight = settingsDialog.getRenderHeight();
                String chosenTheme = settingsDialog.getSelectedTheme();
                int samplesPerPixel = settingsDialog.getSamplesPerPixel();

                JFrame frame = new JFrame("Java Raytracer");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setResizable(false);
                frame.setSize(renderWidth, renderHeight);
                frame.setLocationRelativeTo(null);

                Raytracer raytracer = new Raytracer(chosenTheme, renderWidth, renderHeight, samplesPerPixel);

                JButton exportButton = new JButton("Export PNG");
                exportButton.addActionListener(e -> raytracer.exportImage(frame));

                JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
                buttonPanel.add(exportButton);

                frame.setLayout(new BorderLayout());
                frame.add(raytracer, BorderLayout.CENTER);
                frame.add(buttonPanel, BorderLayout.SOUTH);
                frame.setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}
