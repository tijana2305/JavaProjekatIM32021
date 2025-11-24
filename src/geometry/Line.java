package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Line {
    private Point startPoint;
    private Point endPoint;
    private Color color;
    private boolean selected;

    public Line() {
        this(new Point(), new Point());
    }

    public Line(Point startPoint, Point endPoint) {
        this(startPoint, endPoint, Color.BLACK);
    }

    public Line(Point startPoint, Point endPoint, Color color) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.color = color;
        this.selected = false;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.drawLine(startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());

        if (selected) {
            g.setColor(Color.BLUE);
            startPoint.setSelected(true);
            endPoint.setSelected(true);
            startPoint.draw(g);
            endPoint.draw(g);
            startPoint.setSelected(false);
            endPoint.setSelected(false);
        }
    }

    public boolean contains(int clickX, int clickY) {
        // Distance from point to line
        int x1 = startPoint.getX();
        int y1 = startPoint.getY();
        int x2 = endPoint.getX();
        int y2 = endPoint.getY();

        double distance = Math.abs((y2 - y1) * clickX - (x2 - x1) * clickY + x2 * y1 - y2 * x1) /
                Math.sqrt(Math.pow(y2 - y1, 2) + Math.pow(x2 - x1, 2));

        // Check if point is within line segment bounds
        int minX = Math.min(x1, x2) - 3;
        int maxX = Math.max(x1, x2) + 3;
        int minY = Math.min(y1, y2) - 3;
        int maxY = Math.max(y1, y2) + 3;

        return distance <= 3 && clickX >= minX && clickX <= maxX && clickY >= minY && clickY <= maxY;
    }

    // Getters and Setters
    public Point getStartPoint() {
        return startPoint;
    }

    public void setStartPoint(Point startPoint) {
        this.startPoint = startPoint;
    }

    public Point getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(Point endPoint) {
        this.endPoint = endPoint;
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
        return "Line [from " + startPoint + " to " + endPoint + "]";
    }
}
