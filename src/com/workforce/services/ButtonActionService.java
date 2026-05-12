package com.workforce.services;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ButtonActionService {

    // SEARCH
    public static void search(

            JTextField searchField,

            DefaultTableModel model,

            JLabel totalLabel

    ) {

        SearchService.searchEmployee(

                searchField.getText(),

                model
        );

        totalLabel.setText(

                "Total Employees: "
                        + model.getRowCount()
        );
    }

    // DELETE
    public static void delete(

            JTable table,

            DefaultTableModel model,

            JLabel totalLabel,

            JFrame frame

    ) {

        int row =
                table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(

                    frame,

                    "Select a row!"
            );

            return;
        }

        int id =
                (int) model.getValueAt(row, 0);

        DeleteService.deleteEmployee(

                id,

                row,

                model
        );

        totalLabel.setText(

                "Total Employees: "
                        + model.getRowCount()
        );

        JOptionPane.showMessageDialog(

                frame,

                "Employee Deleted!"
        );
    }

    // UPDATE
    public static void update(

            JTable table,

            DefaultTableModel model,

            JFrame frame

    ) {

        int row =
                table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(

                    frame,

                    "Select a row!"
            );

            return;
        }

        int id =
                (int) model.getValueAt(row, 0);

        String name =
                JOptionPane.showInputDialog(
                        "New Name"
                );

        String role =
                JOptionPane.showInputDialog(
                        "New Role"
                );

        String salary =
                JOptionPane.showInputDialog(
                        "New Salary"
                );

        UpdateService.updateEmployee(

                id,

                name,

                role,

                Double.parseDouble(salary)
        );

        LoadEmployeeService.loadEmployees(model);
    }

    // REFRESH
    public static void refresh(

            DefaultTableModel model,

            JLabel totalLabel

    ) {

        LoadEmployeeService.loadEmployees(model);

        totalLabel.setText(

                "Total Employees: "
                        + model.getRowCount()
        );
    }

    // EXPORT
    public static void export(

            DefaultTableModel model,

            JFrame frame

    ) {

        ExportService.exportData(model);

        JOptionPane.showMessageDialog(

                frame,

                "Export Successful!"
        );
    }
}
