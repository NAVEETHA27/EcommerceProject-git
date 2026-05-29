package controller;

import dao.SaleDAO;
import model.Sale;

public class SaleController {

    SaleDAO dao = new SaleDAO();

    public void addSale(String username,
                        String productName,
                        int quantity,
                        double totalAmount) {

        Sale sale = new Sale(
                username,
                productName,
                quantity,
                totalAmount
        );

        dao.addSale(sale);
    }

    public void viewSales() {

        dao.viewSales();
    }
}