package dialogs;

import geometry.Donut;

import javax.swing.*;
import java.awt.*;

public class DlgDonut extends JDialog {
    private JTextField txtX;
    private JTextField txtY;
    private JTextField txtOuterRadius;
    private JTextField txtInnerRadius;
    private JButton btnEdgeColor;
    private JButton btnFillColor;
    private JButton btnOK;
    private JButton btnCancel;

    private Donut donut;
    private boolean confirmed = false;

    private Color edgeColor = Color.BLACK;
    private Color fillColor = Color.WHITE;

    public DlgDonut(Frame parent, String title, boolean modal) {
        super(parent, title, modal);
        initComponents();
    }

    public DlgDonut(Frame parent, String title, boolean modal, Donut donut) {
        super(parent, title, modal);
        this.donut = donut;
        this.edgeColor = donut.getEdgeColor();
        this.fillColor = donut.getFillColor();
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
        panel.add(new JLabel("X (Center):"), gbc);

        gbc.gridx = 1;
        txtX = new JTextField(10);
        panel.add(txtX, gbc);

        // Y Coordinate
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Y (Center):"), gbc);

        gbc.gridx = 1;
        txtY = new JTextField(10);
        panel.add(txtY, gbc);

        // Outer Radius
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Outer Radius:"), gbc);

        gbc.gridx = 1;
        txtOuterRadius = new JTextField(10);
        panel.add(txtOuterRadius, gbc);

        // Inner Radius
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Inner Radius:"), gbc);

        gbc.gridx = 1;
        txtInnerRadius = new JTextField(10);
        panel.add(txtInnerRadius, gbc);

        // Edge Color
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Edge Color:"), gbc);

        gbc.gridx = 1;
        btnEdgeColor = new JButton("Choose Color");
        btnEdgeColor.setBackground(edgeColor);
        btnEdgeColor.addActionListener(e -> {
            Color color = JColorChooser.showDialog(DlgDonut.this, "Choose Edge Color", edgeColor);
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
            Color color = JColorChooser.showDialog(DlgDonut.this, "Choose Fill Color", fillColor);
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
        if (donut != null) {
            txtX.setText(String.valueOf(donut.getX()));
            txtY.setText(String.valueOf(donut.getY()));
            txtOuterRadius.setText(String.valueOf(donut.getRadius()));
            txtInnerRadius.setText(String.valueOf(donut.getInnerRadius()));
            btnEdgeColor.setBackground(donut.getEdgeColor());
            btnFillColor.setBackground(donut.getFillColor());
        }
    }

    private boolean validateInput() {
        try {
            int x = Integer.parseInt(txtX.getText().trim());
            int y = Integer.parseInt(txtY.getText().trim());
            int outerRadius = Integer.parseInt(txtOuterRadius.getText().trim());
            int innerRadius = Integer.parseInt(txtInnerRadius.getText().trim());

            // Validate radiuses
            if (outerRadius <= 0 || innerRadius <= 0) {
                JOptionPane.showMessageDialog(this, "Radiuses must be greater than 0!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            if (innerRadius >= outerRadius) {
                JOptionPane.showMessageDialog(this, "Inner radius must be smaller than outer radius!",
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

            if (donut == null) {
                donut = new Donut(x, y, outerRadius, innerRadius, edgeColor, fillColor);
            } else {
                donut.setX(x);
                donut.setY(y);
                donut.setRadius(outerRadius);
                donut.setInnerRadius(innerRadius);
                donut.setEdgeColor(edgeColor);
                donut.setFillColor(fillColor);
            }

            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Donut getDonut() {
        return donut;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
