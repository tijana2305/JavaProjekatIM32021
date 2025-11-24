package dialogs;

import geometry.Circle;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DlgCircle extends JDialog {
    private JTextField txtX;
    private JTextField txtY;
    private JTextField txtRadius;
    private JButton btnEdgeColor;
    private JButton btnFillColor;
    private JButton btnOK;
    private JButton btnCancel;

    private Circle circle;
    private boolean confirmed = false;
    private boolean readOnly = false;

    private Color edgeColor = Color.BLACK;
    private Color fillColor = Color.WHITE;

    // Constructor for adding new circle
    public DlgCircle(Frame parent, String title, boolean modal) {
        super(parent, title, modal);
        this.readOnly = false;
        initComponents();
    }

    // Constructor for viewing/editing existing circle
    public DlgCircle(Frame parent, String title, boolean modal, Circle circle, boolean readOnly) {
        super(parent, title, modal);
        this.circle = circle;
        this.readOnly = readOnly;
        this.edgeColor = circle.getEdgeColor();
        this.fillColor = circle.getFillColor();
        initComponents();
        populateFields();
    }

    private void initComponents() {
        setSize(400, 300);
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
        panel.add(new JLabel("X Coordinate:"), gbc);

        gbc.gridx = 1;
        txtX = new JTextField(10);
        txtX.setEditable(!readOnly);
        panel.add(txtX, gbc);

        // Y Coordinate
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Y Coordinate:"), gbc);

        gbc.gridx = 1;
        txtY = new JTextField(10);
        txtY.setEditable(!readOnly);
        panel.add(txtY, gbc);

        // Radius
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Radius:"), gbc);

        gbc.gridx = 1;
        txtRadius = new JTextField(10);
        txtRadius.setEditable(!readOnly);
        panel.add(txtRadius, gbc);

        // Edge Color
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Edge Color:"), gbc);

        gbc.gridx = 1;
        btnEdgeColor = new JButton("Choose Color");
        btnEdgeColor.setBackground(edgeColor);
        btnEdgeColor.setEnabled(!readOnly);
        btnEdgeColor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Color color = JColorChooser.showDialog(DlgCircle.this, "Choose Edge Color", edgeColor);
                if (color != null) {
                    edgeColor = color;
                    btnEdgeColor.setBackground(edgeColor);
                }
            }
        });
        panel.add(btnEdgeColor, gbc);

        // Fill Color
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Fill Color:"), gbc);

        gbc.gridx = 1;
        btnFillColor = new JButton("Choose Color");
        btnFillColor.setBackground(fillColor);
        btnFillColor.setEnabled(!readOnly);
        btnFillColor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Color color = JColorChooser.showDialog(DlgCircle.this, "Choose Fill Color", fillColor);
                if (color != null) {
                    fillColor = color;
                    btnFillColor.setBackground(fillColor);
                }
            }
        });
        panel.add(btnFillColor, gbc);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        btnOK = new JButton("OK");
        btnOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateInput()) {
                    confirmed = true;
                    dispose();
                }
            }
        });

        btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmed = false;
                dispose();
            }
        });

        if (readOnly) {
            btnOK.setText("Close");
            buttonPanel.add(btnOK);
        } else {
            buttonPanel.add(btnOK);
            buttonPanel.add(btnCancel);
        }

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        add(panel);
    }

    private void populateFields() {
        if (circle != null) {
            txtX.setText(String.valueOf(circle.getX()));
            txtY.setText(String.valueOf(circle.getY()));
            txtRadius.setText(String.valueOf(circle.getRadius()));
            btnEdgeColor.setBackground(circle.getEdgeColor());
            btnFillColor.setBackground(circle.getFillColor());
        }
    }

    private boolean validateInput() {
        if (readOnly) {
            return true; // Skip validation in read-only mode
        }

        try {
            int x = Integer.parseInt(txtX.getText().trim());
            int y = Integer.parseInt(txtY.getText().trim());
            int radius = Integer.parseInt(txtRadius.getText().trim());

            // Validate radius
            if (radius <= 0) {
                JOptionPane.showMessageDialog(this, "Radius must be greater than 0!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Validate coordinates (reasonable bounds)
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

            // Create or update circle
            if (circle == null) {
                circle = new Circle(x, y, radius, edgeColor, fillColor);
            } else {
                circle.setX(x);
                circle.setY(y);
                circle.setRadius(radius);
                circle.setEdgeColor(edgeColor);
                circle.setFillColor(fillColor);
            }

            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Circle getCircle() {
        return circle;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
