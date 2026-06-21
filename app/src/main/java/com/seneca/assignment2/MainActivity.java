package com.seneca.assignment2;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView selectedProductTextView;
    TextView quantityTextView;
    TextView totalTextView;

    ListView productListView;

    Button buyButton;
    Button managerButton;

    ProductListAdapter productAdapter;

    int selectedProductIndex = -1;
    String selectedQuantity = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        selectedProductTextView = findViewById(R.id.selectedProductTextView);
        quantityTextView = findViewById(R.id.quantityTextView);
        totalTextView = findViewById(R.id.totalTextView);

        productListView = findViewById(R.id.productListView);

        buyButton = findViewById(R.id.buyButton);
        managerButton = findViewById(R.id.managerButton);

        productAdapter = new ProductListAdapter(this);
        productListView.setAdapter(productAdapter);

        setupProductList();
        setupNumberButtons();
        setupBuyButton();
        setupManagerButton();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (productAdapter != null) {
            productAdapter.notifyDataSetChanged();
        }
    }

    private void setupProductList() {
        productListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedProductIndex = position;

                Product selectedProduct = StoreService.shared.products.get(position);

                selectedProductTextView.setText("Selected Product: " + selectedProduct.name);

                selectedQuantity = "";
                quantityTextView.setText("Quantity: 0");
                totalTextView.setText("Total: $0.00");
            }
        });
    }

    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.button0,
                R.id.button1,
                R.id.button2,
                R.id.button3,
                R.id.button4,
                R.id.button5,
                R.id.button6,
                R.id.button7,
                R.id.button8,
                R.id.button9
        };

        for (int i = 0; i < numberButtonIds.length; i++) {
            Button button = findViewById(numberButtonIds[i]);

            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Button clickedButton = (Button) view;
                    String number = clickedButton.getText().toString();

                    selectedQuantity = selectedQuantity + number;

                    quantityTextView.setText("Quantity: " + selectedQuantity);

                    updateTotal();
                }
            });
        }
    }

    private void updateTotal() {
        if (selectedProductIndex == -1 || selectedQuantity.isEmpty()) {
            totalTextView.setText("Total: $0.00");
            return;
        }

        int amount = Integer.parseInt(selectedQuantity);

        Product selectedProduct = StoreService.shared.products.get(selectedProductIndex);

        double total = amount * selectedProduct.price;

        totalTextView.setText("Total: $" + String.format("%.2f", total));
    }

    private void setupBuyButton() {
        buyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                buyProduct();
            }
        });
    }

    private void buyProduct() {
        if (selectedProductIndex == -1) {
            Toast.makeText(this, "Please select a product first.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedQuantity.isEmpty()) {
            Toast.makeText(this, "Please enter a quantity.", Toast.LENGTH_SHORT).show();
            return;
        }

        int amount = Integer.parseInt(selectedQuantity);

        if (amount <= 0) {
            Toast.makeText(this, "Quantity must be more than 0.", Toast.LENGTH_SHORT).show();
            return;
        }

        Product selectedProduct = StoreService.shared.products.get(selectedProductIndex);

        if (amount > selectedProduct.quantity) {
            Toast.makeText(this, "Not enough quantity in stock.", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = StoreService.shared.buyProduct(selectedProductIndex, amount);

        if (success) {
            Toast.makeText(this, "Purchase completed.", Toast.LENGTH_SHORT).show();

            productAdapter.notifyDataSetChanged();
            resetPurchase();
        }
    }

    private void setupManagerButton() {
        managerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, ManagerActivity.class);
                startActivity(intent);
            }
        });
    }

    private void resetPurchase() {
        selectedProductIndex = -1;
        selectedQuantity = "";

        selectedProductTextView.setText("Selected Product: None");
        quantityTextView.setText("Quantity: 0");
        totalTextView.setText("Total: $0.00");
    }
}