package com.workforce;

import java.sql.*;

public class EmployeeDAO {

        public void addEmployee(Employee emp) throws Exception {
            Connection con = DBConnection.getConnection();

            String q = "INSERT INTO employees(name, role, salary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, emp.name);
            ps.setString(2, emp.role);
            ps.setDouble(3, emp.salary);

            ps.executeUpdate();
            System.out.println("Employee Added!");
        }

        public void viewEmployees() throws Exception {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM employees");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("role") + " | " +
                                rs.getDouble("salary")
                );
            }
        }

        public void deleteEmployee(int id) throws Exception {
            Connection con = DBConnection.getConnection();

            String q = "DELETE FROM employees WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Employee Deleted!");
        }
// Update Employee

    public void updateEmployee(int id, String role, double salary) throws Exception {
        Connection con = DBConnection.getConnection();

        String q = "UPDATE employees SET role=?, salary=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(q);

        ps.setString(1, role);
        ps.setDouble(2, salary);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Employee Updated!");
        else
            System.out.println("Employee Not Found!");
    }

    //Search Employee

    public void searchEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String q = "SELECT * FROM employees WHERE id=?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " | " +
                      rs.getString("role") + " | " +
                            rs.getDouble("salary")
            );
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    public void employeeCount() throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM employees");

        if (rs.next()) {
            System.out.println("Total Employees: " + rs.getInt("total"));
        }
    }
}

