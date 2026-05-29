package view;

import controller.ProductController;
import controller.SaleController;
import controller.UserController;
import java.util.Scanner;

public class MainView {

    Scanner sc = new Scanner(System.in);

    UserController uc = new UserController();
    ProductController pc = new ProductController();
    SaleController scn = new SaleController();

    public void start() {

        while(true) {

            System.out.println("\n===== E-COMMERCE =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Username: ");
                    String ruser = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String rpass = sc.nextLine();

                    uc.register(ruser, rpass);

                    break;

                case 2:

                    System.out.print("Enter Username: ");
                    String luser = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String lpass = sc.nextLine();

                    if(uc.login(luser, lpass)) {

                        System.out.println("Login Successful!");

                        productMenu();

                    } else {

                        System.out.println("Invalid Credentials!");
                    }

                    break;

                case 3:

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }

    public void productMenu() {

        while(true) {

            System.out.println("\n===== PRODUCT MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Buy Product");
            System.out.println("4. View Sales Details");
            System.out.println("5. Logout");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock: ");
                    int stock = sc.nextInt();

                    sc.nextLine();

                    pc.addProduct(name, price, stock);

                    break;

                case 2:

                    pc.viewProducts();

                    break;

                case 3:

                    buyProduct();

                    break;

                case 4:

                    scn.viewSales();

                    break;

                case 5:

                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }

    public void buyProduct() {

        try {

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            sc.nextLine();

            double price = 0;

            java.sql.Connection con =
                    dao.DBConnection.getConnection();

            String query =
                    "SELECT * FROM products WHERE name=?";

            java.sql.PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, productName);

            java.sql.ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                price = rs.getDouble("price");

                int stock = rs.getInt("stock");

                if(qty > stock) {

                    System.out.println("Insufficient Stock!");

                    return;
                }

                double total = price * qty;

                String updateQuery =
                "UPDATE products SET stock = stock - ? WHERE name=?";

                java.sql.PreparedStatement ups =
                        con.prepareStatement(updateQuery);

                ups.setInt(1, qty);
                ups.setString(2, productName);

                ups.executeUpdate();

                scn.addSale(
                        username,
                        productName,
                        qty,
                        total
                );

                System.out.println("Purchase Successful!");
                System.out.println("Total Amount: Rs." + total);

            } else {

                System.out.println("Product Not Found!");
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}