package com.seneca.assignment2;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class HistoryRecyclerAdapter extends RecyclerView.Adapter<HistoryRecyclerAdapter.HistoryViewHolder> {

    public interface OnHistoryClickListener {
        void onHistoryClick(int position);
    }

    OnHistoryClickListener listener;

    public HistoryRecyclerAdapter(OnHistoryClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.history_row, parent, false);
        return new HistoryViewHolder(rowView);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, final int position) {
        PurchaseHistory history = StoreService.shared.historyList.get(position);

        holder.productNameText.setText(history.productName);
        holder.quantityText.setText("Quantity: " + history.quantity);
        holder.totalText.setText("Total: $" + String.format("%.2f", history.totalPrice));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.onHistoryClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return StoreService.shared.historyList.size();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {

        TextView productNameText;
        TextView quantityText;
        TextView totalText;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);

            productNameText = itemView.findViewById(R.id.historyProductName);
            quantityText = itemView.findViewById(R.id.historyQuantity);
            totalText = itemView.findViewById(R.id.historyTotal);
        }
    }
}