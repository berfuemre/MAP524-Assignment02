package com.seneca.assignment2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RestockActivity extends AppCompatActivity {

    ListView restockProductListView;
    EditText restockQuantityEditText;
    TextView selectedProductTextView;
    TextView currentQuantityTextView;

    Button okButton;
    Button cancelButton;

    ProductListAdapter productAdapter;

    int selectedProductIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restock);

        restockProductListView = findViewById(R.id.restockProductListView);
        restockQuantityEditText = findViewById(R.id.restockQuantityEditText);
        selectedProductTextView = findViewById(R.id.restockSelectedProductTextView);
        currentQuantityTextView = findViewById(R.id.currentQuantityTextView);

        okButton = findViewById(R.id.restockOkButton);
        cancelButton = findViewById(R.id.restockCancelButton);

        productAdapter = new ProductListAdapter(this);
        restockProductListView.setAdapter(productAdapter);

        restockProductListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                selectedProductIndex = position;

                Product selectedProduct = StoreService.shared.products.get(position);

                selectedProductTextView.setText("Selected Product: " + selectedProduct.name);
                currentQuantityTextView.setText("Current Quantity: " + selectedProduct.quantity);
            }
        });

        okButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                restockProduct();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void restockProduct() {

        if (selectedProductIndex == -1) {
            Toast.makeText(this, "Please select an item.", Toast.LENGTH_SHORT).show();
            return;
        }

        String quantityText = restockQuantityEditText.getText().toString();

        if (quantityText.isEmpty()) {
            Toast.makeText(this, "Please enter a quantity.", Toast.LENGTH_SHORT).show();
            return;
        }

        int amount = Integer.parseInt(quantityText);

        if (amount <= 0) {
            Toast.makeText(this, "Quantity must be more than 0.", Toast.LENGTH_SHORT).show();
            return;
        }

        StoreService.shared.restockProduct(selectedProductIndex, amount);

        Product selectedProduct = StoreService.shared.products.get(selectedProductIndex);

        selectedProductTextView.setText("Selected Product: " + selectedProduct.name);
        currentQuantityTextView.setText("Current Quantity: " + selectedProduct.quantity);

        productAdapter.notifyDataSetChanged();

        Toast.makeText(this, "Product restocked.", Toast.LENGTH_SHORT).show();

        restockQuantityEditText.setText("");
    }
}