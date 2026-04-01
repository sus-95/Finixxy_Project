package com.finixxy.finixxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class GoalsAdapter extends RecyclerView.Adapter<GoalsAdapter.ViewHolder> {
    private ArrayList<GoalModel> list;

    public GoalsAdapter(ArrayList<GoalModel> list) { this.list = list; }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_goal, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        GoalModel goal = list.get(position);
        holder.title.setText(goal.getTitle());
        holder.amount.setText("₹0 / ₹" + (int)goal.getTargetAmount());

        // This shows your "Daily Saving" logic
        holder.tip.setText("✨ Save ₹" + goal.getDailySaving() + "/day to reach your goal!");
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, amount, tip;
        public ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.goalTitle);
            amount = itemView.findViewById(R.id.goalAmountText);
            tip = itemView.findViewById(R.id.dailySavingTip);
        }
    }
}