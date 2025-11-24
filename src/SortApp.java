import dialogs.DlgCircle;
import geometry.Circle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SortApp extends JFrame {
    private ArrayList<Circle> circleList;
    private DefaultListModel<Circle> listModel;
    private JList<Circle> listCircles;
    private JButton btnAdd;
    private JButton btnSort;

    public SortApp() {
     
        setTitle("Sort - Tijana Krstic IM3-2021");

        circleList = new ArrayList<>();
        listModel = new DefaultListModel<>();

        initComponents();
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        
        listCircles = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(listCircles);
        add(scrollPane, BorderLayout.CENTER);

        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        btnAdd = new JButton("Add Circle");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCircle();
            }
        });
        buttonPanel.add(btnAdd);

        btnSort = new JButton("Sort by Area (Descending)");
        btnSort.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortByArea();
            }
        });
        buttonPanel.add(btnSort);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addCircle() {
        DlgCircle dialog = new DlgCircle(this, "Add Circle", true);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Circle circle = dialog.getCircle();
            circleList.add(circle);
            refreshList();
        }
    }

    private void sortByArea() {
        if (circleList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No circles to sort!", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        
        Collections.sort(circleList, new Comparator<Circle>() {
            @Override
            public int compare(Circle c1, Circle c2) {
                return Double.compare(c2.area(), c1.area()); // Descending order
            }
        });

        refreshList();
    }

    private void refreshList() {
        listModel.clear();

     
        for (Circle circle : circleList) {
            listModel.addElement(circle);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SortApp().setVisible(true);
            }
        });
    }
}
