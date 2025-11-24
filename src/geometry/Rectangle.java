package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Rectangle {
    private Point upperLeft;
    private int width;
    private int height;
    private Color edgeColor;
    private Color fillColor;
    private boolean selected;

    public Rectangle() {
        this(new Point(), 0, 0);
    }

    public Rectangle(Point upperLeft, int width, int height) {
        this(upperLeft, width, height, Color.BLACK, Color.WHITE);
    }

    public Rectangle(Point upperLeft, int width, int height, Color edgeColor, Color fillColor) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.edgeColor = edgeColor;
        this.fillColor = fillColor;
        this.selected = false;
    }

    public void draw(Graphics g) {
        // Fill rectangle
        g.setColor(fillColor);
        g.fillRect(upperLeft.getX(), upperLeft.getY(), width, height);

        // Draw edge
        g.setColor(edgeColor);
        g.drawRect(upperLeft.getX(), upperLeft.getY(), width, height);

        // Draw selection indicator
        if (selected) {
            g.setColor(Color.BLUE);
            g.drawRect(upperLeft.getX() - 2, upperLeft.getY() - 2, width + 4, height + 4);
        }
    }

    public boolean contains(int clickX, int clickY) {
        return clickX >= upperLeft.getX() && clickX <= upperLeft.getX() + width &&
               clickY >= upperLeft.getY() && clickY <= upperLeft.getY() + height;
    }

    // Getters and Setters
    public Point getUpperLeft() {
        return upperLeft;
    }

    public void setUpperLeft(Point upperLeft) {
        this.upperLeft = upperLeft;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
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
        return "Rectangle [upperLeft=" + upperLeft + ", width=" + width + ", height=" + height + "]";
    }
}
