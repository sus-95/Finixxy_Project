package com.finixxy.finixxy;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class AIChatActivity extends AppCompatActivity {

    private EditText messageInput;
    private ImageButton sendButton;
    private TextView historyLog;
    private ScrollView chatScrollView;
    private SharedPreferences originalPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_chat);

        messageInput = findViewById(R.id.messageInput);
        sendButton = findViewById(R.id.sendButton);
        historyLog = findViewById(R.id.historyLog);
        chatScrollView = findViewById(R.id.chatScrollView);

        originalPrefs = getSharedPreferences("FinixxyPrefs", MODE_PRIVATE);

        historyLog.setText("Fynlo: Hey Sushant! Balance is looking solid. How can I help you reach your goals today? 💸\n\n");

        sendButton.setOnClickListener(v -> handleSendMessage());
    }

    private void handleSendMessage() {
        String query = messageInput.getText().toString().trim();
        if (query.isEmpty()) return;

        // User text is now white and visible in the log
        historyLog.append("You: " + query + "\n\n");
        messageInput.setText("");
        scrollToBottom();

        new Handler().postDelayed(() -> {
            String response = generateResponse(query.toLowerCase());
            historyLog.append("Fynlo: " + response + "\n\n");
            scrollToBottom();
        }, 700);
    }

    private String generateResponse(String query) {
        Gson gson = new Gson();
        String json = originalPrefs.getString("transactions", null);
        Type type = new TypeToken<ArrayList<Transaction>>() {}.getType();
        ArrayList<Transaction> list = gson.fromJson(json, type);
        if (list == null) list = new ArrayList<>();

        double income = 0, expense = 0;
        for (Transaction t : list) {
            if (t.getType().equalsIgnoreCase("Income")) income += t.getAmount();
            else expense += t.getAmount();
        }
        double balance = income - expense;

        // --- NEW SMART LOGIC ---
        if (query.contains("laptop") || query.contains("buy")) {
            double laptopPrice = 60000; // Example target
            if (balance >= laptopPrice) return "You already have enough! ₹" + balance + " is ready for that upgrade. Go for it! 💻";
            double shortBy = laptopPrice - balance;
            return "You're ₹" + shortBy + " away from a new laptop. Based on your spending, you could reach this in about 3 months if you save ₹20k/month!";
        }

        if (query.contains("advice")) {
            if (expense > (income * 0.7)) return "Your expenses are taking up " + (int)((expense/income)*100) + "% of your income. Try cutting back on non-essentials this week!";
            return "You're doing great! You've saved ₹" + balance + " this month. Consider putting some into a high-yield goal.";
        }

        if (query.contains("income")) return "Total tracked income: ₹" + income + ". Let's keep those numbers growing! 📈";
        if (query.contains("spent") || query.contains("expense")) return "Total spent: ₹" + expense + ". Want to review your biggest categories?";
        if (query.contains("balance")) return "Current Balance: ₹" + balance + ". " + (balance > 5000 ? "Looking sharp! ✨" : "A bit tight this month.");

        return "I'm your Finixxy AI. Ask me about your 'balance', 'advice' on spending, or your 'laptop' goal!";
    }

    private void scrollToBottom() {
        chatScrollView.post(() -> chatScrollView.fullScroll(ScrollView.FOCUS_DOWN));
    }
}

