package services;

import java.sql.*;
import config.DBConnection;

public class ExpenseDAO {

    public void addExpense(int userId, double amount, String category, String description, String date) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO expenses(user_id,amount,category,description,date) VALUES (?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setDouble(2, amount);
            ps.setString(3, category);
            ps.setString(4, description);
            ps.setDate(5, Date.valueOf(date));

            ps.executeUpdate();
            System.out.println("✅ Expense added.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewExpenses(int userId) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM expenses WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== EXPENSE LIST =====");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("expense_id") + " | " +
                    rs.getDate("date") + " | " +
                    rs.getString("category") + " | ₹" +
                    rs.getDouble("amount") + " | " +
                    rs.getString("description")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void monthlyTotal(int userId, int year, int month) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT SUM(amount) FROM expenses WHERE user_id=? AND YEAR(date)=? AND MONTH(date)=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, year);
            ps.setInt(3, month);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Total for " + year + "-" + month + ": ₹" + rs.getDouble(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void smartSuggestion(int userId) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT category, SUM(amount) AS total FROM expenses WHERE user_id=? GROUP BY category ORDER BY total DESC LIMIT 1";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("⚠ You spend most on: " + rs.getString("category"));
                System.out.println("💡 Try reducing this expense.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}