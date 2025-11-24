import geometry.Donut;

import javax.swing.*;
import java.awt.*;

/**
 * TEST PROGRAM za Donut klasu
 *
 * Prikazuje jedan Donut oblik na ekranu
 */
public class TestDonut extends JFrame {

    public TestDonut() {
        setTitle("TEST - Donut");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Test 1: Donut sa outer=100, inner=50, centar (200, 200)
                Donut donut1 = new Donut(200, 200, 100, 50, Color.ORANGE, Color.PINK);
                donut1.draw(g);

                g.setColor(Color.BLACK);
                g.drawString("Donut: outer=100, inner=50", 10, 20);
                g.drawString("Centar: (200, 200)", 10, 35);
                g.drawString("Boja: PINK ispuna, ORANGE ivica", 10, 50);

                // Crveni krstić na centru
                g.setColor(Color.RED);
                g.drawLine(195, 200, 205, 200);
                g.drawLine(200, 195, 200, 205);
            }
        };
        panel.setBackground(Color.WHITE);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestDonut().setVisible(true));
    }
}
