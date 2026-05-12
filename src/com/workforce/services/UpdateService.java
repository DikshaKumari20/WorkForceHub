package com.workforce.services;

import java.sql.*;

import com.workforce.DBConnection;

public class UpdateService {

    public static void updateEmployee(

            int id,
            String name,
            String role,
            double salary

    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String q =
                    "UPDATE employees SET name=?, role=?, salary=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setString(1, name);

            ps.setString(2, role);

            ps.setDouble(3, salary);

            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}