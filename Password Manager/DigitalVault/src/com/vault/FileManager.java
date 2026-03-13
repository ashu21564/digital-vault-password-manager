package com.vault;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "vault.txt";

    public static void saveAccounts(ArrayList<Account> accounts) {

        try(PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            for(Account acc : accounts) {

                pw.println(acc.getWebsite() + "," +
                           acc.getUsername() + "," +
                           acc.getPassword());
            }

        } catch(Exception e) {
            System.out.println("Error saving data.");
        }
    }

    public static ArrayList<Account> loadAccounts() {

        ArrayList<Account> list = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while((line = br.readLine()) != null) {

                String[] data = line.split(",");

                list.add(new Account(data[0],data[1],data[2]));
            }

        } catch(Exception e) {}

        return list;
    }
}