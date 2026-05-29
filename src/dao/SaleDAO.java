package dao;

import model.Sale;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class SaleDAO {

    Connection con;

    public SaleDAO() {

        con = DBConnection.getConnection();
    }

    public void addSale(Sale sale) {

        try {

            String query =
            "INSERT INTO sales(username, product_name, quantity, total_amount) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, sale.getUsername());
            ps.setString(2, sale.getProductName());
            ps.setInt(3, sale.getQuantity());
            ps.setDouble(4, sale.getTotalAmount());

            ps.executeUpdate();

            System.out.println("Sale Recorded Successfully!");

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public void viewSales() {

        try {

            String query = "SELECT * FROM sales";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== SALES DETAILS =====");

            while(rs.next()) {

                System.out.println(

                    rs.getInt("sale_id") + " | " +
                    rs.getString("username") + " | " +
                    rs.getString("product_name") + " | Qty: " +
                    rs.getInt("quantity") + " | Rs." +
                    rs.getDouble("total_amount") + " | " +
                    rs.getTimestamp("sale_date")
                );
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}