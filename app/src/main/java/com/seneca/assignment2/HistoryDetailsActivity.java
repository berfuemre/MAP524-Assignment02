package com.seneca.assignment2;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryDetailsActivity extends AppCompatActivity {

    TextView productNameTextView;
    TextView quantityTextView;
    TextView totalTextView;
    TextView dateTextView;

    Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_details);

        productNameTextView = findViewById(R.id.detailsProductName);
        quantityTextView = findViewById(R.id.detailsQuantity);
        totalTextView = findViewById(R.id.detailsTotal);
        dateTextView = findViewById(R.id.detailsDate);
        backButton = findViewById(R.id.detailsBackButton);

        int historyIndex = getIntent().getIntExtra("historyIndex", -1);

        if (historyIndex != -1) {
            PurchaseHistory history = StoreService.shared.historyList.get(historyIndex);

            productNameTextView.setText("Product: " + history.productName);
            quantityTextView.setText("Quantity: " + history.quantity);
            totalTextView.setText("Total: $" + String.format("%.2f", history.totalPrice));
            dateTextView.setText("Purchase Date: " + history.purchaseDate);
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
