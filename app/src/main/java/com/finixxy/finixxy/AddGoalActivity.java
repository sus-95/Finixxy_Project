package com.finixxy.finixxy;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

public class AddGoalActivity extends AppCompatActivity {

    private EditText goalNameInput, targetAmountInput, dateInput;
    private Button saveGoalBtn;
    private Calendar calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_goal);

        goalNameInput = findViewById(R.id.goalNameInput);
        targetAmountInput = findViewById(R.id.targetAmountInput);
        dateInput = findViewById(R.id.dateInput);
        saveGoalBtn = findViewById(R.id.saveGoalBtn);
        calendar = Calendar.getInstance();

        // Date Picker Dialog
        dateInput.setOnClickListener(v -> {
            new DatePickerDialog(AddGoalActivity.this, (view, year, month, dayOfMonth) -> {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, month);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                dateInput.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        saveGoalBtn.setOnClickListener(v -> {
            String name = goalNameInput.getText().toString();
            String amountStr = targetAmountInput.getText().toString();
            String dateStr = dateInput.getText().toString();

            if (!name.isEmpty() && !amountStr.isEmpty() && !dateStr.isEmpty()) {
                saveGoalToList(name, amountStr);
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveGoalToList(String name, String amountStr) {
        float targetAmount = Float.parseFloat(amountStr);
        long msDiff = calendar.getTimeInMillis() - System.currentTimeMillis();
        long daysLeft = TimeUnit.MILLISECONDS.toDays(msDiff);
        if (daysLeft <= 0) daysLeft = 1;
        float dailySaving = targetAmount / daysLeft;

        SharedPreferences sharedPref = getSharedPreferences("FinixxyGoals", Context.MODE_PRIVATE);
        Gson gson = new Gson();

        // 1. Retrieve existing list
        String json = sharedPref.getString("goals_list", null);
        Type type = new TypeToken<ArrayList<GoalModel>>() {}.getType();
        ArrayList<GoalModel> goalList = (json == null) ? new ArrayList<>() : gson.fromJson(json, type);

        // 2. Add new goal
        goalList.add(new GoalModel(name, targetAmount, 0.0, daysLeft, dailySaving));

        // 3. Save updated list
        String updatedJson = gson.toJson(goalList);
        sharedPref.edit().putString("goals_list", updatedJson).apply();

        Toast.makeText(this, "Goal Added! Target: ₹" + (int)dailySaving + "/day", Toast.LENGTH_SHORT).show();
        finish();
    }
}