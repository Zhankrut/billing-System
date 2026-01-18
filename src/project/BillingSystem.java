package project;

import java.util.ArrayList;
import java.util.Scanner;

import static project.Customer.searchCustomer;
import static project.Customer.createCustomer;
import static project.product.printProduct;

public class BillingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char choice;
        System.out.println("Current working directory: " + System.getProperty("user.dir"));

        System.out.println("=======================================================");

        System.out.println("Enter the type of product you want to purchase\nA. Grocery\nB. Electronics:\nC. Clothing\nD. Kitchen appliances ");
        choice = scanner.next().charAt(0);

        if(choice == 'A' || choice == 'a'){
            printProduct("grocery_products.csv");
        }
        else if(choice == 'B' || choice == 'b'){
            printProduct("electronics_products.csv");
        } else if (choice == 'C' || choice == 'c') {
            printProduct("clothing_products.csv");
        } else if (choice == 'D' || choice == 'd') {
            printProduct("kitchen_appliances.csv");
        } else {
            System.out.println("Invalid product type");
            return;
        }

        System.out.println("---------------------------------------------");
        System.out.println("To finish the purchase, enter 'n' or 'N'");
        System.out.println("To view the products again, enter the class 'A' or 'B'");
        System.out.println("To add to the cart, enter the product id and quantity (e.g., 1 2)");

        ArrayList<Integer> productID = new ArrayList<>();
        ArrayList<Integer> Quantity = new ArrayList<>();

        Cart.AddToCart(productID, Quantity, scanner);

        System.out.println("Would you like to remove any item? (y/n): ");
        char removeChoice = scanner.next().charAt(0);
        if(removeChoice == 'y' || removeChoice == 'Y'){
            Cart.RemoveFromCart(productID, Quantity, scanner);
        }

        Cart.ReviewCart(productID, Quantity);

        // get user mobile no to get bill
        System.out.println("Enter the mobile no. to generate the bill: ");
        String mobileNo =  scanner.next();
        String[] userData = searchCustomer(mobileNo);




        if(userData == null){
            System.out.println("Customer not found!");
            createCustomer(mobileNo,scanner);
            userData = searchCustomer(mobileNo);
            if(userData == null){
                System.out.println("Customer cannot be added successfully.");
            }else{
                // Generating the bill
                double totalAmount = Calculation.calculate(productID, Quantity);
                System.out.println("Total Bill: " + totalAmount);
                BillGeneration.generateBill(userData, productID, Quantity, totalAmount);
            }
        }else{
            // Generating the bill
            System.out.println("Customer found!");
            double totalAmount = Calculation.calculate(productID, Quantity);
            System.out.println("Total Bill: " + totalAmount);
            BillGeneration.generateBill(userData, productID, Quantity, totalAmount);
        }

        scanner.close();
    }
}
