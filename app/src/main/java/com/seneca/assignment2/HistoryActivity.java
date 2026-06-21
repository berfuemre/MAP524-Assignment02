package com.seneca.assignment2;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class HistoryActivity extends AppCompatActivity {

    RecyclerView historyRecyclerView;
    Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        historyRecyclerView = findViewById(R.id.historyRecyclerView);
        backButton = findViewById(R.id.historyBackButton);

        historyRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        HistoryRecyclerAdapter adapter = new HistoryRecyclerAdapter(new HistoryRecyclerAdapter.OnHistoryClickListener() {
            @Override
            public void onHistoryClick(int position) {
                Intent intent = new Intent(HistoryActivity.this, HistoryDetailsActivity.class);
                intent.putExtra("historyIndex", position);
                startActivity(intent);
            }
        });

        historyRecyclerView.setAdapter(adapter);

        if (StoreService.shared.historyList.isEmpty()) {
            Toast.makeText(this, "No purchase history yet.", Toast.LENGTH_SHORT).show();
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}