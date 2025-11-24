package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Circle {
    private int x; // X coordinate of center
    private int y; // Y coordinate of center
    private int radius;
    private Color edgeColor;
    private Color fillColor;
    private boolean selected;

    // Constructors
    public Circle() {
        this(0, 0, 0);
    }

    public Circle(int x, int y, int radius) {
        this(x, y, radius, Color.BLACK, Color.WHITE);
    }

    public Circle(int x, int y, int radius, Color edgeColor, Color fillColor) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.edgeColor = edgeColor;
        this.fillColor = fillColor;
        this.selected = false;
    }

    // Draw method
    public void draw(Graphics g) {
        // Fill circle
        g.setColor(fillColor);
        g.fillOval(x - radius, y - radius, 2 * radius, 2 * radius);

        // Draw edge
        g.setColor(edgeColor);
        g.drawOval(x - radius, y - radius, 2 * radius, 2 * radius);

        // Draw selection indicator
        if (selected) {
            g.setColor(Color.BLUE);
            g.drawRect(x - radius - 2, y - radius - 2, 2 * radius + 4, 2 * radius + 4);
        }
    }

    // Calculate area
    public double area() {
        return Math.PI * radius * radius;
    }

    // Contains point (for selection)
    public boolean contains(int clickX, int clickY) {
        double distance = Math.sqrt(Math.pow(clickX - x, 2) + Math.pow(clickY - y, 2));
        return distance <= radius;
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

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public Color getEdgeColor() {
        return edgeColor;
    }

    public void setEdgeColor(Color edgeColor) {
        this.edgeColor = edgeColor;
    }

    public Color getFillColor() {
        return fillColor;
    }

    public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @Override
    public String toString() {
        return "Circle [Radius=" + radius + ", Area=" + String.format("%.2f", area()) + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Circle circle = (Circle) obj;
        return x == circle.x && y == circle.y && radius == circle.radius;
    }
}
