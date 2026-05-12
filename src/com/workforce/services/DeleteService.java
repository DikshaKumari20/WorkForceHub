package com.workforce.services;

import javax.swing.table.DefaultTableModel;
import java.sql.*;

import com.workforce.DBConnection;

public class DeleteService {

    public static void deleteEmployee(
            int id,
            int row,
            DefaultTableModel model
    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String q =
                    "DELETE FROM employees WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setInt(1, id);

            ps.executeUpdate();

            model.removeRow(row);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
