package simpleFactory;

import simpleFactory.client.LoginScreen;

public class Main {
    static void main(String[] args) {
        LoginScreen ls = new LoginScreen();
         ls.render("Mac");
    }
}
