import geometry.Point;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/**
 * JEDNOSTAVAN TEST PROGRAM za Point klasu
 *
 * Klikni bilo gde na belu površinu - pojaviće se CRNA TAČKA
 */
public class TestPoint extends JFrame {
    private ArrayList<Point> points = new ArrayList<>();
    private JPanel drawingPanel;

    public TestPoint() {
        setTitle("TEST - Point (Klikni bilo gde da napraviš tačku)");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Drawing panel
        drawingPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Draw all points
                for (Point point : points) {
                    point.draw(g);
                }

                // Draw instructions
                g.setColor(Color.GRAY);
                g.drawString("Klikni bilo gde da napraviš crnu tačku!", 10, 20);
                g.drawString("Broj tačaka: " + points.size(), 10, 40);
            }
        };
        drawingPanel.setBackground(Color.WHITE);

        // Mouse listener
        drawingPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Create new point at click position
                Point point = new Point(e.getX(), e.getY(), Color.BLACK);
                points.add(point);

                // Repaint to show the new point
                drawingPanel.repaint();

                System.out.println("Tačka kreirana na: (" + e.getX() + ", " + e.getY() + ")");
                System.out.println("Ukupno tačaka: " + points.size());
            }
        });

        add(drawingPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestPoint().setVisible(true));
    }
}
