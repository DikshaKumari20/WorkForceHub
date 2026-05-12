package com.workforce.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.workforce.services.*;
import com.workforce.ui.helpers.*;

public class ViewEmployeeFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    JTextField searchField;

    JLabel totalLabel;

    JButton searchBtn,
            deleteBtn,
            updateBtn,
            refreshBtn,
            exportBtn;

    public ViewEmployeeFrame() {

        setTitle("Employees");

        setSize(650, 420);

        setLayout(null);

        initialize();

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );
    }

    void initialize() {

        model = new DefaultTableModel(

                new String[]{
                        "ID",
                        "Name",
                        "Role",
                        "Salary"
                }, 0
        );

        table =
                TableHelper.createTable(
                        model,
                        this
                );

        createUI();

        loadData();

        actions();
    }

    void createUI() {

        searchField = new JTextField();

        searchField.setBounds(
                20, 270, 150, 25
        );

        add(searchField);

        searchBtn =
                ButtonHelper.createButton(
                        "Search",
                        180, 270,
                        100, 25,
                        this
                );

        deleteBtn =
                ButtonHelper.createButton(
                        "Delete",
                        290, 270,
                        100, 25,
                        this
                );

        updateBtn =
                ButtonHelper.createButton(
                        "Update",
                        400, 270,
                        100, 25,
                        this
                );

        exportBtn =
                ButtonHelper.createButton(
                        "Export TXT",
                        510, 270,
                        110, 25,
                        this
                );

        refreshBtn =
                ButtonHelper.createButton(
                        "Refresh",
                        20, 320,
                        120, 30,
                        this
                );

        totalLabel =
                new JLabel(
                        "Total Employees: 0"
                );

        totalLabel.setBounds(
                180, 320, 200, 30
        );

        add(totalLabel);
    }

    void loadData() {

        LoadEmployeeService.loadEmployees(
                model
        );

        totalLabel.setText(

                "Total Employees: "
                        + model.getRowCount()
        );
    }

    void actions() {

        searchBtn.addActionListener(e ->

                ButtonActionService.search(
                        searchField,
                        model,
                        totalLabel
                )
        );

        deleteBtn.addActionListener(e ->

                ButtonActionService.delete(
                        table,
                        model,
                        totalLabel,
                        this
                )
        );

        updateBtn.addActionListener(e ->

                ButtonActionService.update(
                        table,
                        model,
                        this
                )
        );

        refreshBtn.addActionListener(e ->

                ButtonActionService.refresh(
                        model,
                        totalLabel
                )
        );

        exportBtn.addActionListener(e ->

                ButtonActionService.export(
                        model,
                        this
                )
        );
    }
}