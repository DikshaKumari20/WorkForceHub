package com.workforce.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

import com.workforce.DBConnection;
import com.workforce.ui.helpers.StyleHelper;

public class AttendanceFrame extends JFrame {

    JComboBox<String> employeeBox;

    JComboBox<String> statusBox;

    JTextField dateField;

    JTable table;

    DefaultTableModel model;

    JButton saveBtn;

    public AttendanceFrame() {

        setTitle("Attendance Management");

        setSize(750, 550);

        setLayout(null);

        getContentPane().setBackground(
                StyleHelper.backgroundColor()
        );

        // PANEL
        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBounds(
                30, 20, 670, 470
        );

        panel.setBackground(
                StyleHelper.panelColor()
        );

        add(panel);

        // TITLE
        JLabel title =
                new JLabel("Attendance");

        title.setFont(
                StyleHelper.titleFont()
        );

        title.setBounds(
                240, 20, 250, 35
        );

        panel.add(title);

        // EMPLOYEE
        JLabel empLabel =
                new JLabel("Employee");

        empLabel.setFont(
                StyleHelper.normalFont()
        );

        empLabel.setBounds(
                40, 90, 120, 30
        );

        panel.add(empLabel);

        employeeBox =
                new JComboBox<>();

        employeeBox.setBounds(
                160, 90, 180, 35
        );

        panel.add(employeeBox);

        // DATE
        JLabel dateLabel =
                new JLabel("Date");

        dateLabel.setFont(
                StyleHelper.normalFont()
        );

        dateLabel.setBounds(
                40, 140, 120, 30
        );

        panel.add(dateLabel);

        dateField =
                new JTextField();

        dateField.setBounds(
                160, 140, 180, 35
        );

        StyleHelper.styleField(
                dateField
        );

        panel.add(dateField);

        // STATUS
        JLabel statusLabel =
                new JLabel("Status");

        statusLabel.setFont(
                StyleHelper.normalFont()
        );

        statusLabel.setBounds(
                40, 190, 120, 30
        );

        panel.add(statusLabel);

        statusBox =
                new JComboBox<>(

                        new String[] {
                                "Present",
                                "Absent"
                        }

                );

        statusBox.setBounds(
                160, 190, 180, 35
        );

        panel.add(statusBox);

        // SAVE BUTTON
        saveBtn =
                new JButton("Save Attendance");

        saveBtn.setBounds(
                90, 260, 200, 45
        );

        StyleHelper.applyHover(
                saveBtn
        );

        panel.add(saveBtn);

        // TABLE
        model =
                new DefaultTableModel();

        model.addColumn("Employee");

        model.addColumn("Date");

        model.addColumn("Status");

        table =
                new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                360, 90, 270, 260
        );

        panel.add(scrollPane);

        // LOAD DATA
        loadEmployees();

        loadAttendance();

        // SAVE ACTION
        saveBtn.addActionListener(e -> {

            saveAttendance();

        });

        setLocationRelativeTo(null);

        setVisible(true);
    }

    // LOAD EMPLOYEE NAMES
    void loadEmployees() {

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(

                            "SELECT name FROM employees"

                    );

            while (rs.next()) {

                employeeBox.addItem(
                        rs.getString("name")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // SAVE ATTENDANCE
    void saveAttendance() {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(

                            "INSERT INTO attendance(employee_name,date,status) VALUES(?,?,?)"

                    );

            ps.setString(
                    1,
                    employeeBox.getSelectedItem().toString()
            );

            ps.setString(
                    2,
                    dateField.getText()
            );

            ps.setString(
                    3,
                    statusBox.getSelectedItem().toString()
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Attendance Saved"
            );

            model.setRowCount(0);

            loadAttendance();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // LOAD ATTENDANCE
    void loadAttendance() {

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(

                            "SELECT * FROM attendance"

                    );

            while (rs.next()) {

                model.addRow(

                        new Object[] {

                                rs.getString(
                                        "employee_name"
                                ),

                                rs.getString(
                                        "date"
                                ),

                                rs.getString(
                                        "status"
                                )
                        }
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
