package view;

import controller.ProductController;
import controller.UserController;
import java.util.Scanner;

public class MainView {

    Scanner sc = new Scanner(System.in);

    UserController uc = new UserController();
    ProductController pc = new ProductController();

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
            System.out.println("3. Logout");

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

                    pc.addProduct(name, price, stock);

                    break;

                case 2:

                    pc.viewProducts();

                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}