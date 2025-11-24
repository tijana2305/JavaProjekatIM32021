package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

public class Donut extends Circle {
    private int innerRadius;

    public Donut() {
        this(0, 0, 0, 0);
    }

    public Donut(int x, int y, int outerRadius, int innerRadius) {
        super(x, y, outerRadius);
        this.innerRadius = innerRadius;
    }

    public Donut(int x, int y, int outerRadius, int innerRadius, Color edgeColor, Color fillColor) {
        super(x, y, outerRadius, edgeColor, fillColor);
        this.innerRadius = innerRadius;
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Create outer circle
        Ellipse2D outer = new Ellipse2D.Double(getX() - getRadius(), getY() - getRadius(),
                                                2 * getRadius(), 2 * getRadius());

        // Create inner circle (hole)
        Ellipse2D inner = new Ellipse2D.Double(getX() - innerRadius, getY() - innerRadius,
                                                2 * innerRadius, 2 * innerRadius);

        // Fill the donut (outer - inner)
        Area donutArea = new Area(outer);
        donutArea.subtract(new Area(inner));

        g2d.setColor(getFillColor());
        g2d.fill(donutArea);

        // Draw edges
        g2d.setColor(getEdgeColor());
        g2d.draw(outer);
        g2d.draw(inner);

        // Draw selection indicator
        if (isSelected()) {
            g2d.setColor(Color.BLUE);
            g2d.drawRect(getX() - getRadius() - 2, getY() - getRadius() - 2,
                        2 * getRadius() + 4, 2 * getRadius() + 4);
        }
    }

    @Override
    public boolean contains(int clickX, int clickY) {
        double distance = Math.sqrt(Math.pow(clickX - getX(), 2) + Math.pow(clickY - getY(), 2));
        return distance >= innerRadius && distance <= getRadius();
    }

    @Override
    public double area() {
        return super.area() - Math.PI * innerRadius * innerRadius;
    }

    public int getInnerRadius() {
        return innerRadius;
    }

    public void setInnerRadius(int innerRadius) {
        this.innerRadius = innerRadius;
    }

    @Override
    public String toString() {
        return "Donut [x=" + getX() + ", y=" + getY() + ", outer=" + getRadius() +
               ", inner=" + innerRadius + ", area=" + String.format("%.2f", area()) + "]";
    }
}
