package controller;

import dao.UserDAO;
import model.User;

public class UserController {

    UserDAO dao = new UserDAO();

    public void register(String username, String password) {

        User u = new User(username, password);

        dao.register(u);
    }

    public boolean login(String username, String password) {

        return dao.login(username, password);
    }
}