import dialogs.DlgCircle;
import geometry.Circle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

public class StackApp extends JFrame {
    private Stack<Circle> stack;
    private DefaultListModel<Circle> listModel;
    private JList<Circle> listCircles;
    private JButton btnAdd;
    private JButton btnRemove;

    public StackApp() {
        
        setTitle("Stack - Tijana Krstic IM3-2021");

        stack = new Stack<>();
        listModel = new DefaultListModel<>();

        initComponents();
        setSize(500, 400);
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

        btnAdd = new JButton("Add Circle to Stack");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCircleToStack();
            }
        });
        buttonPanel.add(btnAdd);

        btnRemove = new JButton("Remove Circle from Stack");
        btnRemove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeCircleFromStack();
            }
        });
        buttonPanel.add(btnRemove);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addCircleToStack() {
        DlgCircle dialog = new DlgCircle(this, "Add Circle", true);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Circle circle = dialog.getCircle();
            stack.push(circle);
            refreshList();
        }
    }

    private void removeCircleFromStack() {
        if (stack.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Stack is empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Circle circle = stack.pop();

        
        DlgCircle dialog = new DlgCircle(this, "Removed Circle", true, circle, true);
        dialog.setVisible(true);

        refreshList();
    }

    private void refreshList() {
        listModel.clear();

       
        for (int i = stack.size() - 1; i >= 0; i--) {
            listModel.addElement(stack.get(i));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new StackApp().setVisible(true);
            }
        });
    }
}
