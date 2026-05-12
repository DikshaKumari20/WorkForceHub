package com.workforce.ui;

import javax.swing.*;
import com.workforce.EmployeeDAO;
import com.workforce.Employee;

public class AddEmployeeFrame extends JFrame {

    JTextField nameField, roleField, salaryField;

    public AddEmployeeFrame() {

        setTitle("Add Employee");
        setSize(350, 300);
        setLayout(null);

        JLabel n = new JLabel("Name");
        n.setBounds(30, 30, 100, 25);
        add(n);

        nameField = new JTextField();
        nameField.setBounds(120, 30, 150, 25);
        add(nameField);

        JLabel r = new JLabel("Role");
        r.setBounds(30, 70, 100, 25);
        add(r);

        roleField = new JTextField();
        roleField.setBounds(120, 70, 150, 25);
        add(roleField);

        JLabel s = new JLabel("Salary");
        s.setBounds(30, 110, 100, 25);
        add(s);

        salaryField = new JTextField();
        salaryField.setBounds(120, 110, 150, 25);
        add(salaryField);

        JButton save = new JButton("Save");
        save.setBounds(120, 160, 100, 30);
        add(save);

        // ✔ FIXED PART (TRY-CATCH ADDED)
        save.addActionListener(e -> {

            try {
                String name = nameField.getText();
                String role = roleField.getText();

                if (name.isEmpty() || role.isEmpty() || salaryField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required!");
                    return;
                }

                double salary = Double.parseDouble(salaryField.getText());

                if (salary < 0) {
                    JOptionPane.showMessageDialog(this, "Salary cannot be negative!");
                    return;
                }

                EmployeeDAO dao = new EmployeeDAO();
                dao.addEmployee(new Employee(name, role, salary));

                JOptionPane.showMessageDialog(this, "Employee Saved Successfully!");

                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Salary must be a number!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}