package services;

import java.sql.*;
import config.DBConnection;
import models.User;

public class UserDAO {

    public boolean register(User u) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, u.name);
            ps.setString(2, u.email);
            ps.setString(3, u.password);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int login(String email, String password) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT user_id FROM users WHERE email=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getInt("user_id");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}