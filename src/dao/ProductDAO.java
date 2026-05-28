package dao;

import java.sql.*;
import model.Product;

public class ProductDAO {

    Connection con;

    public ProductDAO() {
        con = DBConnection.getConnection();
    }

    public void addProduct(Product p) {

        try {

            String query =
                    "INSERT INTO products(name,price,stock) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getStock());

            ps.executeUpdate();

            System.out.println("Product Added!");

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public void viewProducts() {

        try {

            String query = "SELECT * FROM products";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== PRODUCTS =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | Rs." +
                        rs.getDouble("price") + " | Stock: " +
                        rs.getInt("stock")
                );
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}