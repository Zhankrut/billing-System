package project;

import java.io.*;

public class product {
    public static String[] searchProduct(String filePath, int productId) {
        String file = "src\\project\\data\\" + filePath;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values[0].equals(String.valueOf(productId))) {
                    return values;
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
        return null;
    }

    public static void printProduct(String filePath) {
        String file = "src\\project\\data\\" + filePath;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                System.out.printf("%-5s %-25s %-10s %-15s %n", values[0], values[1], values[2], values[3]);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }
}
