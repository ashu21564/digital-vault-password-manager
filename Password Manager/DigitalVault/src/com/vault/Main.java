package com.vault;

import java.util.Scanner;

public class Main {

    private static final String MASTER_PASSWORD = "admin123";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Master Password: ");
        String input = sc.nextLine();

        if(!input.equals(MASTER_PASSWORD)) {
            System.out.println("Access Denied!");
            return;
        }

        VaultManager vault = new VaultManager();

        while(true) {

            System.out.println("\n===== DIGITAL VAULT =====");
            System.out.println("1 Add Account");
            System.out.println("2 View Accounts");
            System.out.println("3 Generate Strong Password");
            System.out.println("4 Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Website: ");
                    String website = sc.nextLine();

                    System.out.print("Username: ");
                    String username = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    vault.addAccount(website,username,password);
                    break;

                case 2:

                    vault.viewAccounts();
                    break;

                case 3:

                    System.out.print("Password length: ");
                    int len = sc.nextInt();

                    String generated = PasswordGenerator.generatePassword(len);

                    System.out.println("Generated Password: " + generated);
                    break;

                case 4:

                    System.out.println("Vault Closed.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}