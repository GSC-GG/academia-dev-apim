package academiadev;

import java.util.HashMap;
import java.util.Scanner;

import academiadev.helpers.Default;
import academiadev.menu.AdminMenu;
import academiadev.menu.UserMenu;
import academiadev.users.User;

public class Main {
    public static void main(String[] args) {
        Default d = new Default();
        d.Start();
        AdminMenu admM = new AdminMenu();
        UserMenu userM = new UserMenu();

        System.out.println("Enter your email: ");
        Scanner scanner = new Scanner(System.in);
        String email = scanner.next();
        HashMap<Integer, User> users = d.getUsers();
        users.forEach((_, v) -> {
            if (v.getEmail().equals(email)) {
                if (v.getPrivilege()) {
                    admM.menu(d);
                } else {
                    userM.menu(d, email);
                }
            } else {
                System.out.println("Email not found");
            }
        });
    }

}
