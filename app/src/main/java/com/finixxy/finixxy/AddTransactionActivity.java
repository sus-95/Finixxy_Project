package com.finixxy.finixxy;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class AddTransactionActivity extends AppCompatActivity {

    private EditText amountInput;
    private RadioButton incomeRadio, expenseRadio;
    private Spinner categorySpinner;
    private Button saveButton;
    private ArrayList<Transaction> transactions;
    private SharedPreferences prefs;
    private String KEY_TRANSACTIONS = "transactions";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        amountInput = findViewById(R.id.amountInput);
        incomeRadio = findViewById(R.id.incomeRadio);
        expenseRadio = findViewById(R.id.expenseRadio);
        categorySpinner = findViewById(R.id.categorySpinner);
        saveButton = findViewById(R.id.saveButton);

        prefs = getSharedPreferences("FinixxyPrefs", MODE_PRIVATE);

        loadTransactions();

        expenseRadio.setOnClickListener(v -> categorySpinner.setVisibility(View.VISIBLE));
        incomeRadio.setOnClickListener(v -> categorySpinner.setVisibility(View.GONE));

        saveButton.setOnClickListener(v -> saveTransaction());
    }

    private void loadTransactions() {
        String json = prefs.getString(KEY_TRANSACTIONS, null);
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Transaction>>(){}.getType();
        if (json == null) {
            transactions = new ArrayList<>();
        } else {
            transactions = gson.fromJson(json, type);
        }
    }

    private void saveTransaction() {
        String amountStr = amountInput.getText().toString();
        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show();
            return;
        }

        int amount = Integer.parseInt(amountStr);
        String type = incomeRadio.isChecked() ? "Income" : "Expense";
        String category = incomeRadio.isChecked() ? "Income" : categorySpinner.getSelectedItem().toString();

        // 1. Add to the list
        Transaction newTransaction = new Transaction(type, amount, category);
        transactions.add(newTransaction);

        // 2. CALCULATE NEW TOTALS
        float currentBalance = prefs.getFloat("current_balance", 0.0f);
        float totalIncome = prefs.getFloat("total_income", 0.0f);
        float totalExpense = prefs.getFloat("total_expense", 0.0f);

        if (type.equals("Income")) {
            currentBalance += amount;
            totalIncome += amount;
        } else {
            currentBalance -= amount;
            totalExpense += amount;
        }

        // 3. SAVE TO SHARED PREFERENCES
        SharedPreferences.Editor editor = prefs.edit();
        editor.putFloat("current_balance", currentBalance);
        editor.putFloat("total_income", totalIncome);
        editor.putFloat("total_expense", totalExpense);

        Gson gson = new Gson();
        String updatedJson = gson.toJson(transactions);
        editor.putString(KEY_TRANSACTIONS, updatedJson);
        editor.apply();

        Toast.makeText(this, "Transaction Saved", Toast.LENGTH_SHORT).show();
        finish(); // Go back to Dashboard
    }
}