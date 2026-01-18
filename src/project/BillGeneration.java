package project;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;

import static project.product.searchProduct;

public class BillGeneration {
    public static void generateBill(String[] userdata , ArrayList<Integer> productID, ArrayList<Integer> Quantity,double total) {
        // to get the directory path
        String directoryPath = "src\\project\\Bills\\bills"+userdata[1];
        File directory = new File(directoryPath);
        if (directory.exists()) {
            System.out.println("bill has been created in directory  " + directoryPath);
        } else {
            if (directory.mkdirs()) {
                System.out.println("Directory created successfully.\n Address "+directoryPath);
            } else {
                System.out.println("Failed to create directory.");
            }
        }

        if(directory.exists()){
            Date date = new Date();
            String bill =directoryPath+ "\\bill_" + date.getTime() + ".txt"; // Using time to avoid name collision
            File file = new File(bill);
            String smileyFace =
                    """
                                 *****    \s
                               *       *  \s
                              *  O   O  * \s
                              *    ^    * \s
                              *   '-'   * \s
                               *       *  \s
                                 *****    \s
                            """;

            try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                bw.write("        AtoZ general store   ");
                bw.newLine();
                bw.write("       Near AtoZ chock Hatia ");
                bw.newLine();
                bw.write("--------------------------------------");
                bw.newLine();
                bw.write("Name: " + userdata[0]);
                bw.newLine();
                bw.write("Phone: " + userdata[1]);
                bw.newLine();
                bw.write("Email: " + userdata[2]);
                bw.newLine();

                bw.write("Date: " + date);
                bw.newLine();
                bw.write("=====================================");
                bw.newLine();
                bw.write("Products purchased: ");
                bw.newLine();
                String header = String.format("%-5s %-25s %-10s %-15s %-10s", "ID", "Name", "Price", "Discount(%)", "Quantity");
                bw.write(header);
                bw.newLine();

                for (Integer integer : productID) {
                    String[] product = searchProduct("grocery_products.csv", integer);
                    if (product == null) {
                        product = searchProduct("electronics_products.csv", integer);
                    }
                    if(product == null) {
                        product = searchProduct("clothing_products.csv", integer);
                    }
                    if (product == null) {
                        product = searchProduct("kitchen_appliances.csv", integer);
                    }


                    if (product != null) {
                        bw.write(String.format("%-5s %-25s %-10s %-15s %-10d", product[0], product[1], product[2], product[3]+"%", Quantity.get(productID.indexOf(integer))));
                        bw.newLine();
                    }
                }

                bw.write("Total purchase: "+total);
                bw.newLine();
                bw.write("=====================================");
                bw.newLine();
                bw.write(smileyFace);
                bw.newLine();

                bw.write("Thank you for shopping with us!");
                System.out.println("Bill generated successfully!");
            }
            catch(IOException e){
                System.out.println("An error occurred while generating the bill: " + e.getMessage());
            }
        }else{
            System.out.println("Bill cannot be generated as the directory does not exist.");
        }

    }
}
