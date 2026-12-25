package ui;

import model.Gender;
import service.*;

import java.util.Scanner;

public class MainMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final UserRepository repository = new UserRepository();
    private final AuthService auth = new AuthService(repository, new OtpService());
    private final DashboardMenu dashboard = new DashboardMenu(scanner, repository);

    private String ask(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    public void start() {
        while (true) {
            System.out.println("\n1. Register  2. Login  0. Exit");
            try {
                switch (ask("Choice")) {
                    case "1" -> register();
                    case "2" -> dashboard.start(auth.login(ask("Number"), ask("PIN")));
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void register() throws Exception {
        String phone = ask("Number");
        Gender gender = Gender.valueOf(ask("Gender (MALE/FEMALE/OTHER)").toUpperCase());
        String name = ask("Name");
        String nid = ask("NID");
        String pin = ask("5-digit PIN");
        if (!pin.equals(ask("Confirm PIN"))) {
            System.out.println("PINs do not match.");
            return;
        }
        auth.register(name, phone, nid, gender, pin, scanner);
        System.out.println("Registered. You got a 100 Tk bonus.");
    }
}