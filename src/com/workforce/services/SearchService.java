package com.workforce.services;

import javax.swing.table.DefaultTableModel;
import java.sql.*;

import com.workforce.DBConnection;

public class SearchService {

    public static void searchEmployee(

            String keyword,

            DefaultTableModel model

    ) {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            String q =
                    "SELECT * FROM employees WHERE name LIKE ?";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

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