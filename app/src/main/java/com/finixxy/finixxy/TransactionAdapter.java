package com.finixxy.finixxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    private ArrayList<Transaction> transactionList;

    public TransactionAdapter(ArrayList<Transaction> transactionList) {
        this.transactionList = transactionList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView typeText;
        TextView subText;
        TextView amountText;
        TextView iconText;

        public ViewHolder(View view) {
            super(view);

            typeText = view.findViewById(R.id.typeText);
            subText = view.findViewById(R.id.subText);
            amountText = view.findViewById(R.id.amountText);
            iconText = view.findViewById(R.id.iconText);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Transaction transaction = transactionList.get(position);

        holder.typeText.setText(transaction.getCategory());
        holder.subText.setText(transaction.getType());

        holder.amountText.setText("₹ " + transaction.getAmount());

        if (transaction.getType().equals("Income")) {

            holder.amountText.setTextColor(0xFF2E7D32);
            holder.iconText.setText("💰");

        } else {

            holder.amountText.setTextColor(0xFFD32F2F);

            String category = transaction.getCategory();

            if(category.equals("Food 🍔"))
                holder.iconText.setText("🍔");

            else if(category.equals("Groceries 🛒"))
                holder.iconText.setText("🛒");

            else if(category.equals("Rent 🏠"))
                holder.iconText.setText("🏠");

            else if(category.equals("Transport 🚕"))
                holder.iconText.setText("🚕");

            else if(category.equals("Shopping 🛍"))
                holder.iconText.setText("🛍");

            else if(category.equals("Bills ⚡"))
                holder.iconText.setText("⚡");

            else
                holder.iconText.setText("💸");
        }
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }
}