//required import statements
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
//TODO: Change the name of the class from AnimationShell to the name of your class
public class AnimationShell extends JPanel {

    //TODO: set the initial width and height of your image
    private static final int WIDTH = 600;
    private static final int HEIGHT = 600;

    //required global variables
    private BufferedImage image;
    private Graphics g;
    private Timer timer;
    private RocketObject rocket; //TODO: change this to whatever object(s) you are animating
    private double[] randomNumsX = new double[100];
    private double[] randomNumsY = new double[100];

    //Constructor required by BufferedImage
    public AnimationShell() {
        //set up Buffered Image and Graphics objects
        image =  new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        g = image.getGraphics();
        rocket = new RocketObject(250, 50, 1, 1, new Color(182, 60, 60), g);
				
		/*TODO: Code to setup the objects you will animate goes here
		        All objects declared above should be initialized here
			    ex. cloud = new Cloud(100, 100, 250, 70, Color.WHITE);
			        cloud.setXSpeed(2);
		*/
        for (int i = 0; i < 99; i ++){
            randomNumsX[i] = Math.random();
        }
        for (int i = 0; i < 99; i ++){
            randomNumsY[i] = Math.random();
        }
        rocket.drawRocket();



        //set up and start the Timer
        timer = new Timer(10, new TimerListener());
        timer.start();

    }

    public static void makeBackground(Graphics g, double[] numsx, double[] numsy, double size) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, 600, 600);
        g.setColor(Color.WHITE);
        for (int i = 0; i < 100; i++) {
            g.fillOval((int) (numsx[i] * 600), (int) (numsy[i] * 600), (int) size, (int) size); // Stars!
        }
    }
    //TimerListener class that is called repeatedly by the timer
    private class TimerListener implements ActionListener {
        int y = 600;
        public void actionPerformed(ActionEvent e) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            y -= 2;
            //if (y < -500) {
            //    y = 600;
            //}

            rocket.setY((int)(Math.sin(y/50.0)*100)+100);
            rocket.setX((int)(Math.cos(y/50.0)*100)+200);
            makeBackground(g, randomNumsX, randomNumsY, 3);
            //makeBackground(g, randomNumsX, randomNumsY, Math.abs(Math.cos(y/100.0)*20));
            IO.println((int)(Math.abs(Math.cos(y/100.0)*20)));
            rocket.drawRocket();
            //IO.println("y was increased!");




            repaint(); //leave this alone, it MUST  be the last thing in this method
        }

    }

    //do not modify this
    public void paintComponent(Graphics g) {
        g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
    }

    //main method with standard graphics code
    public static void main(String[] args) {
        JFrame frame = new JFrame("Animation Shell");
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocation(0, 0);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new AnimationShell()); //TODO: Change this to the name of your class!
        frame.setVisible(true);
    }

}