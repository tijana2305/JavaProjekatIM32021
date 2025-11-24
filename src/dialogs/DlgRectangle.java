package dialogs;

import geometry.Point;
import geometry.Rectangle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DlgRectangle extends JDialog {
    private JTextField txtX;
    private JTextField txtY;
    private JTextField txtWidth;
    private JTextField txtHeight;
    private JButton btnEdgeColor;
    private JButton btnFillColor;
    private JButton btnOK;
    private JButton btnCancel;

    private Rectangle rectangle;
    private boolean confirmed = false;

    private Color edgeColor = Color.BLACK;
    private Color fillColor = Color.WHITE;

    public DlgRectangle(Frame parent, String title, boolean modal) {
        super(parent, title, modal);
        initComponents();
    }

    public DlgRectangle(Frame parent, String title, boolean modal, Rectangle rectangle) {
        super(parent, title, modal);
        this.rectangle = rectangle;
        this.edgeColor = rectangle.getEdgeColor();
        this.fillColor = rectangle.getFillColor();
        initComponents();
        populateFields();
    }

    private void initComponents() {
        setSize(400, 350);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // X Coordinate
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("X (Upper Left):"), gbc);

        gbc.gridx = 1;
        txtX = new JTextField(10);
        panel.add(txtX, gbc);

        // Y Coordinate
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Y (Upper Left):"), gbc);

        gbc.gridx = 1;
        txtY = new JTextField(10);
        panel.add(txtY, gbc);

        // Width
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Width:"), gbc);

        gbc.gridx = 1;
        txtWidth = new JTextField(10);
        panel.add(txtWidth, gbc);

        // Height
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Height:"), gbc);

        gbc.gridx = 1;
        txtHeight = new JTextField(10);
        panel.add(txtHeight, gbc);

        // Edge Color
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Edge Color:"), gbc);

        gbc.gridx = 1;
        btnEdgeColor = new JButton("Choose Color");
        btnEdgeColor.setBackground(edgeColor);
        btnEdgeColor.addActionListener(e -> {
            Color color = JColorChooser.showDialog(DlgRectangle.this, "Choose Edge Color", edgeColor);
            if (color != null) {
                edgeColor = color;
                btnEdgeColor.setBackground(edgeColor);
            }
        });
        panel.add(btnEdgeColor, gbc);

        // Fill Color
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(new JLabel("Fill Color:"), gbc);

        gbc.gridx = 1;
        btnFillColor = new JButton("Choose Color");
        btnFillColor.setBackground(fillColor);
        btnFillColor.addActionListener(e -> {
            Color color = JColorChooser.showDialog(DlgRectangle.this, "Choose Fill Color", fillColor);
            if (color != null) {
                fillColor = color;
                btnFillColor.setBackground(fillColor);
            }
        });
        panel.add(btnFillColor, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel();
        btnOK = new JButton("OK");
        btnOK.addActionListener(e -> {
            if (validateInput()) {
                confirmed = true;
                dispose();
            }
        });
        buttonPanel.add(btnOK);

        btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });
        buttonPanel.add(btnCancel);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        add(panel);
    }

    private void populateFields() {
        if (rectangle != null) {
            txtX.setText(String.valueOf(rectangle.getUpperLeft().getX()));
            txtY.setText(String.valueOf(rectangle.getUpperLeft().getY()));
            txtWidth.setText(String.valueOf(rectangle.getWidth()));
            txtHeight.setText(String.valueOf(rectangle.getHeight()));
            btnEdgeColor.setBackground(rectangle.getEdgeColor());
            btnFillColor.setBackground(rectangle.getFillColor());
        }
    }

    private boolean validateInput() {
        try {
            int x = Integer.parseInt(txtX.getText().trim());
            int y = Integer.parseInt(txtY.getText().trim());
            int width = Integer.parseInt(txtWidth.getText().trim());
            int height = Integer.parseInt(txtHeight.getText().trim());

            // Validate dimensions
            if (width <= 0 || height <= 0) {
                JOptionPane.showMessageDialog(this, "Width and height must be greater than 0!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Validate coordinates
            if (x < 0 || x > 10000) {
                JOptionPane.showMessageDialog(this, "X coordinate must be between 0 and 10000!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            if (y < 0 || y > 10000) {
                JOptionPane.showMessageDialog(this, "Y coordinate must be between 0 and 10000!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            if (rectangle == null) {
                rectangle = new Rectangle(new geometry.Point(x, y), width, height, edgeColor, fillColor);
            } else {
                rectangle.setUpperLeft(new geometry.Point(x, y));
                rectangle.setWidth(width);
                rectangle.setHeight(height);
                rectangle.setEdgeColor(edgeColor);
                rectangle.setFillColor(fillColor);
            }

            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
