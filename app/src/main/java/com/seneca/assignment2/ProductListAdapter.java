package com.seneca.assignment2;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class ProductListAdapter extends BaseAdapter {

    Context context;

    public ProductListAdapter(Context context) {
        this.context = context;
    }

    @Override
    public int getCount() {
        return StoreService.shared.products.size();
    }

    @Override
    public Object getItem(int position) {
        return StoreService.shared.products.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View rowView = LayoutInflater.from(context).inflate(R.layout.product_row, parent, false);

        TextView productNameText = rowView.findViewById(R.id.rowProductName);
        TextView productQuantityText = rowView.findViewById(R.id.rowProductQuantity);
        TextView productPriceText = rowView.findViewById(R.id.rowProductPrice);

        Product product = StoreService.shared.products.get(position);

        productNameText.setText(product.name);
        productQuantityText.setText("Qty: " + product.quantity);
        productPriceText.setText("$" + String.format("%.2f", product.price));

        return rowView;
    }
}
