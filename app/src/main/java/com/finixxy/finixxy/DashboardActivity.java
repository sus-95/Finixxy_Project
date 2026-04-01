package com.finixxy.finixxy;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private TextView balanceText, balanceStatus, monthlyIncomeText, monthlyExpenseText, historyLog;
    private BottomNavigationView bottomNavigation;
    private SharedPreferences originalPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. Initialize UI Elements (Keeping your exact IDs)
        balanceText = findViewById(R.id.balanceText);
        balanceStatus = findViewById(R.id.balanceStatus);
        monthlyIncomeText = findViewById(R.id.monthlyIncomeText);
        monthlyExpenseText = findViewById(R.id.monthlyExpenseText);
        historyLog = findViewById(R.id.historyLog);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Initialize Floating Plus Button (Right side)
        FloatingActionButton addBtn = findViewById(R.id.addTransactionButton);

        // 2. Initialize SharedPreferences (Your existing logic)
        originalPrefs = getSharedPreferences("FinixxyPrefs", MODE_PRIVATE);

        // 3. Floating Plus Button Click Logic
        addBtn.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, AddTransactionActivity.class));
        });

        // 4. Bottom Navigation Logic (Including Fynlo AI in the center)
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                // Stay on Dashboard
                return true;
            } else if (id == R.id.nav_insights) {
                startActivity(new Intent(this, InsightsActivity.class));
                return true;
            } else if (id == R.id.nav_fynlo) {
                // Open Fynlo AI Chat Activity
                startActivity(new Intent(this, AIChatActivity.class));
                return true;
            } else if (id == R.id.nav_goals) {
                startActivity(new Intent(this, GoalsActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });

        // Initial Data Load
        refreshData();
    }

    // --- YOUR EXISTING DATA LOGIC (UNCHANGED) ---
    private void refreshData() {
        Gson gson = new Gson();
        String json = originalPrefs.getString("transactions", null);
        Type type = new TypeToken<ArrayList<Transaction>>() {}.getType();
        ArrayList<Transaction> transactionList = gson.fromJson(json, type);

        if (transactionList == null) {
            transactionList = new ArrayList<>();
        }
        updateUI(transactionList);
    }

    private void updateUI(List<Transaction> transactions) {
        double totalBalance = 0, income = 0, expense = 0;
        StringBuilder historyBuilder = new StringBuilder();

        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("Income")) {
                income += t.getAmount();
                totalBalance += t.getAmount();
            } else {
                expense += t.getAmount();
                totalBalance -= t.getAmount();
            }
            historyBuilder.append(t.getCategory()).append(": ₹").append(t.getAmount()).append("\n");
        }

        // Setting text to your UI components
        balanceText.setText("₹ " + totalBalance);
        monthlyIncomeText.setText("+ ₹ " + income);
        monthlyExpenseText.setText("- ₹ " + expense);

        if (transactions.isEmpty()) {
            historyLog.setText("No transactions yet.");
        } else {
            historyLog.setText(historyBuilder.toString());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Automatically refresh UI when coming back from other activities
        refreshData();
    }
}