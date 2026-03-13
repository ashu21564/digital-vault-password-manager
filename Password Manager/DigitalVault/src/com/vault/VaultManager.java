package com.vault;

import java.util.ArrayList;

public class VaultManager {

    private ArrayList<Account> accounts;

    public VaultManager() {
        accounts = FileManager.loadAccounts();
    }

    public void addAccount(String website,String username,String password) {

        String encrypted = EncryptionUtil.encrypt(password);

        accounts.add(new Account(website,username,encrypted));

        FileManager.saveAccounts(accounts);

        System.out.println("Account saved successfully!");
    }

    public void viewAccounts() {

        if(accounts.isEmpty()) {
            System.out.println("Vault empty.");
            return;
        }

        System.out.println("--------------------------------------");
        System.out.printf("%-15s %-15s %-15s\n","Website","Username","Password");
        System.out.println("--------------------------------------");

        for(Account acc : accounts) {

            String pass = EncryptionUtil.decrypt(acc.getPassword());

            System.out.printf("%-15s %-15s %-15s\n",
                    acc.getWebsite(),
                    acc.getUsername(),
                    pass);
        }
    }
}