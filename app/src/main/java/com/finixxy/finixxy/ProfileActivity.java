package com.finixxy.finixxy;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class ProfileActivity extends AppCompatActivity {

    private TextView userName, userEmail, budgetAmount;
    private TextView statTransactions, statGoals, statHealth;
    private SwitchMaterial notificationSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 1. Initialize Views
        initViews();

        // 2. Load Dynamic Data (Simulated for now, replace with your DB/Prefs logic)
        loadUserData();

        // 3. Setup Listeners
        setupListeners();
    }

    private void initViews() {
        userName = findViewById(R.id.userName);
        userEmail = findViewById(R.id.userEmail);
        budgetAmount = findViewById(R.id.budgetAmount);
        statTransactions = findViewById(R.id.statTransactions);
        statGoals = findViewById(R.id.statGoals);
        statHealth = findViewById(R.id.statHealth);
        notificationSwitch = findViewById(R.id.notificationSwitch);
    }

    private void loadUserData() {
        // Keeping your existing data logic
        userName.setText("Rahul Kumar");
        userEmail.setText("rahul.kumar@student.edu");
        budgetAmount.setText("₹20,000");

        // These stats would typically come from your Transaction/Goal models
        statTransactions.setText("247");
        statGoals.setText("3");
        statHealth.setText("72");
    }

    private void setupListeners() {
        // Premium Switch Feedback
        notificationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "Enabled" : "Disabled";
            Toast.makeText(this, "Notifications " + status, Toast.LENGTH_SHORT).show();
            // Add your SharedPreferences logic here to save state
        });

        // Card Clicks for Navigation
        findViewById(R.id.cardWalletHealth).setOnClickListener(v -> {
            // navigate to Health Activity
        });
    }
}