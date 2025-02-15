package buttoninheritance.drawingbuttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

// Extends ParentDrawingButton to follow SRP and OCP principles
public class SineDrawingButton extends ParentDrawingButton {

    public SineDrawingButton(String text) {
        super(text);
    }

    //  Override plotter() to add the sine plot
    @Override
    protected void plotter(JFrame plotterFrame) {
        plotterFrame.add(new SineDrawer()); // Adds JPanel to draw the sine curve
    }

    // Inner class for drawing the sine function
    private static class SineDrawer extends JPanel {
        private final Timer timer;
        private double angle = 0.0;
        private final List<Point> points;

        public SineDrawer() {
            points = new ArrayList<>();
            timer = new Timer(10, this::updateGraph); //  Calls updateGraph() every 10ms
            timer.start();
        }

        private void updateGraph(ActionEvent e) {
            angle += 0.01;
            int x = (int) (angle * 100);
            int y = (int) ((Math.sin(angle) + 1) * 100); // Sine function
            points.add(new Point(x, y));

            repaint();

            // Stop animation after one full cycle
            if (angle > 2 * Math.PI || x > getWidth()) {
                timer.stop();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (Point point : points) {
                g.fillOval(point.x, point.y, 4, 4);
            }
        }
    }
}
