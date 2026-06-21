package com.seneca.assignment2;


import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class StoreService {

    static StoreService shared = new StoreService();

    ArrayList<Product> products;
    ArrayList<PurchaseHistory> historyList;

    public StoreService() {
        products = new ArrayList<Product>();
        historyList = new ArrayList<PurchaseHistory>();

        products.add(new Product("Milk", 20, 4.50));
        products.add(new Product("Bread", 15, 3.25));
        products.add(new Product("Eggs", 30, 5.99));
        products.add(new Product("Rice", 10, 12.50));
        products.add(new Product("Coffee", 12, 8.75));
    }

    public boolean buyProduct(int productIndex, int amount) {
        Product selectedProduct = products.get(productIndex);

        if (amount > selectedProduct.quantity) {
            return false;
        }

        double total = amount * selectedProduct.price;

        selectedProduct.quantity = selectedProduct.quantity - amount;

        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        PurchaseHistory purchase = new PurchaseHistory(
                selectedProduct.name,
                amount,
                total,
                date
        );

        historyList.add(purchase);

        return true;
    }

    public void restockProduct(int productIndex, int amount) {
        Product selectedProduct = products.get(productIndex);
        selectedProduct.quantity = selectedProduct.quantity + amount;
    }

    public String[] getProductNamesWithDefault() {
        String[] productNames = new String[products.size() + 1];

        productNames[0] = "Select Product";

        for (int i = 0; i < products.size(); i++) {
            productNames[i + 1] = products.get(i).name;
        }

        return productNames;
    }
}