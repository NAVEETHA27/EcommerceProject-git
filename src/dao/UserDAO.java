package dao;

import java.sql.*;
import model.User;

public class UserDAO {

    Connection con;

    public UserDAO() {
        con = DBConnection.getConnection();
    }

    public void register(User u) {

        try {

            String query =
                    "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());

            ps.executeUpdate();

            System.out.println("Registration Successful!");

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public boolean login(String username, String password) {

        try {

            String query =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch(Exception e) {
            System.out.println(e);
        }

        return false;
    }
}