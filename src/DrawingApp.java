import dialogs.*;
import drawing.PnlDrawing;
import geometry.Point;
import geometry.Line;
import geometry.Circle;
import geometry.Donut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DrawingApp extends JFrame {
    private PnlDrawing drawingPanel;
    private JButton btnPoint;
    private JButton btnLine;
    private JButton btnRectangle;
    private JButton btnCircle;
    private JButton btnDonut;
    private JButton btnModify;
    private JButton btnDelete;
    private JToggleButton btnSelect;

    private String currentTool = "SELECT";
    private geometry.Point tempPoint = null; 
    private Object selectedShape = null;
    private Color currentEdgeColor = Color.BLACK;
    private Color currentFillColor = Color.WHITE;

    public DrawingApp() {
       
        setTitle("Drawing - Tijana Krstic IM3-2021");

        initComponents();
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void initComponents() {
        setLayout(new BorderLayout());

      
        drawingPanel = new PnlDrawing();
        drawingPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClick(e.getX(), e.getY());
            }
        });
        add(drawingPanel, BorderLayout.CENTER);

       
        JPanel toolbar = new JPanel();
        toolbar.setLayout(new FlowLayout(FlowLayout.LEFT));

        btnSelect = new JToggleButton("Select");
        btnSelect.setSelected(true);
        btnSelect.addActionListener(e -> currentTool = "SELECT");
        toolbar.add(btnSelect);

        btnPoint = new JButton("Point");
        btnPoint.addActionListener(e -> {
            currentTool = "POINT";
            btnSelect.setSelected(false);
        });
        toolbar.add(btnPoint);

        btnLine = new JButton("Line");
        btnLine.addActionListener(e -> {
            currentTool = "LINE";
            btnSelect.setSelected(false);
            tempPoint = null;
        });
        toolbar.add(btnLine);

        btnRectangle = new JButton("Rectangle");
        btnRectangle.addActionListener(e -> {
            currentTool = "RECTANGLE";
            btnSelect.setSelected(false);
        });
        toolbar.add(btnRectangle);

        btnCircle = new JButton("Circle");
        btnCircle.addActionListener(e -> {
            currentTool = "CIRCLE";
            btnSelect.setSelected(false);
        });
        toolbar.add(btnCircle);

        btnDonut = new JButton("Donut");
        btnDonut.addActionListener(e -> {
            currentTool = "DONUT";
            btnSelect.setSelected(false);
        });
        toolbar.add(btnDonut);

        toolbar.add(new JSeparator(SwingConstants.VERTICAL));

        btnModify = new JButton("Modify");
        btnModify.addActionListener(e -> modifySelected());
        toolbar.add(btnModify);

        btnDelete = new JButton("Delete");
        btnDelete.addActionListener(e -> deleteSelected());
        toolbar.add(btnDelete);

        add(toolbar, BorderLayout.NORTH);
    }

    private void handleMouseClick(int x, int y) {
        switch (currentTool) {
            case "SELECT":
                selectShape(x, y);
                break;
            case "POINT":
                drawPoint(x, y);
                break;
            case "LINE":
                drawLine(x, y);
                break;
            case "RECTANGLE":
                drawRectangle(x, y);
                break;
            case "CIRCLE":
                drawCircle(x, y);
                break;
            case "DONUT":
                drawDonut(x, y);
                break;
        }
    }

    private void selectShape(int x, int y) {
        drawingPanel.deselectAll();
        selectedShape = null;

        Object shape = drawingPanel.getSelectedShape(x, y);

        if (shape != null) {
            selectedShape = shape;
            if (shape instanceof geometry.Point) {
                ((geometry.Point) shape).setSelected(true);
            } else if (shape instanceof Line) {
                ((Line) shape).setSelected(true);
            } else if (shape instanceof Circle) {
                ((Circle) shape).setSelected(true);
            } else if (shape instanceof geometry.Rectangle) {
                ((geometry.Rectangle) shape).setSelected(true);
            }
            drawingPanel.repaint();
        }
    }

    private void drawPoint(int x, int y) {
        geometry.Point point = new geometry.Point(x, y, currentEdgeColor);
        drawingPanel.addShape(point);
    }

    private void drawLine(int x, int y) {
        if (tempPoint == null) {
            tempPoint = new geometry.Point(x, y);
        } else {
            Line line = new Line(tempPoint, new geometry.Point(x, y), currentEdgeColor);
            drawingPanel.addShape(line);
            tempPoint = null;
        }
    }

    private void drawRectangle(int x, int y) {
        DlgRectangle dialog = new DlgRectangle(this, "Draw Rectangle", true);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            geometry.Rectangle rect = dialog.getRectangle();
            rect.setUpperLeft(new geometry.Point(x, y));
            drawingPanel.addShape(rect);
        }
    }

    private void drawCircle(int x, int y) {
        DlgCircle dialog = new DlgCircle(this, "Draw Circle", true);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Circle circle = dialog.getCircle();
            circle.setX(x);
            circle.setY(y);
            drawingPanel.addShape(circle);
        }
    }

    private void drawDonut(int x, int y) {
        DlgDonut dialog = new DlgDonut(this, "Draw Donut", true);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Donut donut = dialog.getDonut();
            donut.setX(x);
            donut.setY(y);
            drawingPanel.addShape(donut);
        }
    }

    private void modifySelected() {
        if (selectedShape == null) {
            JOptionPane.showMessageDialog(this, "Please select a shape first!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedShape instanceof Circle && !(selectedShape instanceof Donut)) {
            DlgCircle dialog = new DlgCircle(this, "Modify Circle", true, (Circle) selectedShape, false);
            dialog.setVisible(true);
            drawingPanel.repaint();
        } else if (selectedShape instanceof Donut) {
            DlgDonut dialog = new DlgDonut(this, "Modify Donut", true, (Donut) selectedShape);
            dialog.setVisible(true);
            drawingPanel.repaint();
        } else if (selectedShape instanceof geometry.Rectangle) {
            DlgRectangle dialog = new DlgRectangle(this, "Modify Rectangle", true, (geometry.Rectangle) selectedShape);
            dialog.setVisible(true);
            drawingPanel.repaint();
        }
    }

    private void deleteSelected() {
        if (selectedShape == null) {
            JOptionPane.showMessageDialog(this, "Please select a shape first!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this shape?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            drawingPanel.removeShape(selectedShape);
            selectedShape = null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DrawingApp().setVisible(true));
    }
}
