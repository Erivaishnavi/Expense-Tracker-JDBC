package com.codegnan.dao;

import com.codegnan.db.DBConnection;
import com.codegnan.model.Expense;
import java.sql.*;

public class ExpenseDAO {

    public static void addExpense(Expense e) {
        String sql = "INSERT INTO expenses(title, category, amount, expense_date) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getTitle());
            ps.setString(2, e.getCategory());
            ps.setDouble(3, e.getAmount());
            ps.setDate(4, e.getDate());
            ps.executeUpdate();
            System.out.println("Expense added successfully.");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void viewExpenses() {
        String sql = "SELECT * FROM expenses";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID | TITLE | CATEGORY | AMOUNT | DATE");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " +
                                   rs.getString(2) + " | " +
                                   rs.getString(3) + " | " +
                                   rs.getDouble(4) + " | " +
                                   rs.getDate(5));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateExpense(int id, double amount) {
        String sql = "UPDATE expenses SET amount=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Updated successfully." : "Expense not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteExpense(int id) {
        String sql = "DELETE FROM expenses WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Deleted successfully." : "Expense not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void totalByCategory(String category) {
        String sql = "SELECT SUM(amount) FROM expenses WHERE category=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Total spent on " + category + " = " + rs.getDouble(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}