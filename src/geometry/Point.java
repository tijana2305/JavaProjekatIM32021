package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Point {
    private int x;
    private int y;
    private Color color;
    private boolean selected;

    public Point() {
        this(0, 0);
    }

    public Point(int x, int y) {
        this(x, y, Color.BLACK);
    }

    public Point(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.selected = false;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x - 2, y - 2, 4, 4);

        if (selected) {
            g.setColor(Color.BLUE);
            g.drawRect(x - 4, y - 4, 8, 8);
        }
    }

    public boolean contains(int clickX, int clickY) {
        double distance = Math.sqrt(Math.pow(clickX - x, 2) + Math.pow(clickY - y, 2));
        return distance <= 3; // Selection tolerance
    }

    // Getters and Setters
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @Override
    public String toString() {
        return "Point [x=" + x + ", y=" + y + "]";
    }
}
