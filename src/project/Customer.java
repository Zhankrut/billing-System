package project;

import java.io.*;
import java.util.Scanner;

public class Customer {
    public static void createCustomer( String phone , Scanner scanner) {
        String name, email;
        System.out.println("Enter customer name: ");
        name = scanner.next();
        System.out.println("Enter customer email: ");
        email = scanner.next();

        String filePath = "src/project/data/Customer.csv";
        File file = new File(filePath);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            bw.write(name + "," + phone + "," + email);
            bw.newLine();
            System.out.println("Data successfully written to the CSV file.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }

    }

    public static String[] searchCustomer(String phone) {
        String filePath = "src/project/data/Customer.csv";
        File file = new File(filePath);
        boolean bool = false;
        String[] userData = new String[3];
        String line;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values[1].equalsIgnoreCase(phone)) {
                    bool = true;
                    userData = values;
                    break;
                }
            }
            if (bool) {
               return userData;
            } else {
                System.out.println("Customer not found.");
                return null;
            }
        } catch(IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
        return null;
    }
}
