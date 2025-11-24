package drawing;

import geometry.Point;
import geometry.Line;
import geometry.Circle;
import geometry.Donut;
import geometry.Rectangle;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PnlDrawing extends JPanel {
    private ArrayList<Object> shapes;

    public PnlDrawing() {
        shapes = new ArrayList<>();
        setBackground(Color.WHITE);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // Draw all shapes
        for (Object shape : shapes) {
            if (shape instanceof Point) {
                ((Point) shape).draw(g);
            } else if (shape instanceof Line) {
                ((Line) shape).draw(g);
            } else if (shape instanceof Donut) {
                ((Donut) shape).draw(g);
            } else if (shape instanceof Circle) {
                ((Circle) shape).draw(g);
            } else if (shape instanceof Rectangle) {
                ((Rectangle) shape).draw(g);
            }
        }
    }

    public void addShape(Object shape) {
        shapes.add(shape);
        repaint();
    }

    public void removeShape(Object shape) {
        shapes.remove(shape);
        repaint();
    }

    public Object getSelectedShape(int x, int y) {
        // Iterate backwards to get last drawn shape first (LIFO for overlapping)
        for (int i = shapes.size() - 1; i >= 0; i--) {
            Object shape = shapes.get(i);

            if (shape instanceof Point && ((Point) shape).contains(x, y)) {
                return shape;
            } else if (shape instanceof Line && ((Line) shape).contains(x, y)) {
                return shape;
            } else if (shape instanceof Donut && ((Donut) shape).contains(x, y)) {
                return shape;
            } else if (shape instanceof Circle && ((Circle) shape).contains(x, y)) {
                return shape;
            } else if (shape instanceof Rectangle && ((Rectangle) shape).contains(x, y)) {
                return shape;
            }
        }
        return null;
    }

    public void deselectAll() {
        for (Object shape : shapes) {
            if (shape instanceof Point) {
                ((Point) shape).setSelected(false);
            } else if (shape instanceof Line) {
                ((Line) shape).setSelected(false);
            } else if (shape instanceof Circle) {
                ((Circle) shape).setSelected(false);
            } else if (shape instanceof Rectangle) {
                ((Rectangle) shape).setSelected(false);
            }
        }
        repaint();
    }

    public ArrayList<Object> getShapes() {
        return shapes;
    }
}
