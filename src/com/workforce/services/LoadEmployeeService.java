package com.workforce.services;

import javax.swing.table.DefaultTableModel;
import java.sql.*;

import com.workforce.DBConnection;

public class LoadEmployeeService {

    public static void loadEmployees(

            DefaultTableModel model

    ) {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM employees"
                    );

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),

                        rs.getString("name"),

                        rs.getString("role"),

                        rs.getDouble("salary")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}