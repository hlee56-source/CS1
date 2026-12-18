import javax.swing.*;
import java.awt.*;

class SettingsDialog extends JDialog {
    private JComboBox<String> themeDropdown;
    private JComboBox<String> resolutionDropdown;
    private JComboBox<String> qualityDropdown;
    private boolean confirmed = false;

    public SettingsDialog() {
        setTitle("Raytracer Settings");
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Theme:"));
        themeDropdown = new JComboBox<>(new String[]{"Light Mode", "Dark Mode"});
        formPanel.add(themeDropdown);

        formPanel.add(new JLabel("Resolution:"));
        resolutionDropdown = new JComboBox<>(new String[]{
                "800 x 600", "1000 x 800", "1280 x 720", "10000 x 8000"
        });
        resolutionDropdown.setSelectedItem("1000 x 800");
        formPanel.add(resolutionDropdown);

        formPanel.add(new JLabel("Render Quality:"));
        qualityDropdown = new JComboBox<>(new String[]{"Fast", "Balanced", "Best"});
        qualityDropdown.setSelectedItem("Balanced");
        formPanel.add(qualityDropdown);
        add(formPanel, BorderLayout.CENTER);

        JButton startButton = new JButton("Save & Launch");
        startButton.addActionListener(e -> {
            confirmed = true;
            dispose();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public String getSelectedTheme() {
        return (String) themeDropdown.getSelectedItem();
    }

    public String getSelectedResolution() {
        return (String) resolutionDropdown.getSelectedItem();
    }

    public int getRenderWidth() {
        return parseResolution()[0];
    }

    public int getRenderHeight() {
        return parseResolution()[1];
    }

    public String getSelectedQuality() {
        return (String) qualityDropdown.getSelectedItem();
    }

    public double getRenderScale() {
        String quality = getSelectedQuality();
        if ("Fast".equals(quality)) return 1.0;
        if ("Best".equals(quality)) return 1.0;
        return 1.0;
    }

    public int getSamplesPerPixel() {
        String quality = getSelectedQuality();
        if ("Fast".equals(quality)) return 1;
        if ("Best".equals(quality)) return 40;
        return 4;
    }

    private int[] parseResolution() {
        String selected = getSelectedResolution();
        String[] parts = selected.split("x");
        try {
            return new int[]{Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim())};
        } catch (Exception e) {
            return new int[]{1000, 800};
        }
    }
}