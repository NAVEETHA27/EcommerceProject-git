package controller;

import dao.ProductDAO;
import model.Product;

public class ProductController {

    ProductDAO dao = new ProductDAO();

    public void addProduct(String name, double price, int stock) {

        Product p = new Product();

        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);

        dao.addProduct(p);
    }

    public void viewProducts() {
        dao.viewProducts();
    }
}