package com.seneca.assignment2;

public class PurchaseHistory {

    String productName;
    int quantity;
    double totalPrice;
    String purchaseDate;

    public PurchaseHistory(String productName, int quantity, double totalPrice, String purchaseDate) {
        this.productName = productName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.purchaseDate = purchaseDate;
    }
}
