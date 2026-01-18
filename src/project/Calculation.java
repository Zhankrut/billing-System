package project;

import java.util.ArrayList;

import static project.product.searchProduct;

public class Calculation {
    public static double calculate (ArrayList<Integer> productID, ArrayList<Integer> Quantity) {
        double totalPrice = 0;

        for(int i = 0; i < productID.size(); i++){
            String[] product = searchProduct("grocery_products.csv", productID.get(i));

            if (product == null) {
                product = searchProduct("electronics_products.csv", productID.get(i));
            }
            if (product == null) {
                product = searchProduct("clothing_products.csv", productID.get(i));
            }
            if (product == null) {
                product = searchProduct("kitchen_appliances.csv", productID.get(i));
            }

            if (product != null) {
                totalPrice += (double)(Integer.parseInt(product[2]) * Quantity.get(i) * (100 - Integer.parseInt(product[3]))) / 100;
            }
        }
        return totalPrice;
    }
}
