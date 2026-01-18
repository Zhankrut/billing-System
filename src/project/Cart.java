package project;

import java.util.ArrayList;
import java.util.Scanner;

import static project.product.printProduct;
import static project.product.searchProduct;

public class Cart {
    public static void AddToCart(ArrayList<Integer> productID, ArrayList<Integer> Quantity, Scanner scanner) {

        while(true){
            System.out.println("Enter Product ID and Quantity (or 'n' to stop): ");
            String productId = scanner.next();
            if(productId.equalsIgnoreCase("n")){
                break;
            }else if(productId.equalsIgnoreCase("A")){
                printProduct("grocery_products.csv");
                continue;
            }else if(productId.equalsIgnoreCase("B")){
                printProduct("electronics_products.csv");
                continue;
            }else if(productId.equalsIgnoreCase("C")){
                printProduct("clothing_products.csv");
                continue;
            }else if(productId.equalsIgnoreCase("D")) {
                printProduct("kitchen_appliances.csv");
                continue;
            }
            System.out.println("Enter quantity: ");
            String quantity = scanner.next();

            productID.add(Integer.parseInt(productId));
            Quantity.add(Integer.parseInt(quantity));
        }
    }

    public static void ReviewCart(ArrayList<Integer> productID, ArrayList<Integer> Quantity) {
        for (Integer integer : productID) {
            String[] product = searchProduct("grocery_products.csv", integer);
            if (product == null) {
                product = searchProduct("electronics_products.csv", integer);
            }
            if(product == null) {
                product = searchProduct("clothing_products.csv", integer);
            }
            if(product == null) {
                product = searchProduct("kitchen_appliances.csv", integer);
            }

            if (product != null) {
                System.out.printf("%-5s %-25s %-10s %-15s %-10d%n", product[0], product[1], product[2], product[3], Quantity.get(productID.indexOf(integer)));
            }
        }
    }

    public static void RemoveFromCart(ArrayList<Integer> productID, ArrayList<Integer> Quantity, Scanner scanner) {
        System.out.println("Enter the product ID to remove from the cart");
        int id = scanner.nextInt();
        for(int i = 0; i < productID.size(); i++){
            if(productID.get(i) == id){
                productID.remove(i);
                Quantity.remove(i);
                break;
            }
        }
    }
}


