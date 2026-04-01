package com.finixxy.finixxy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class GoalsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView totalSavedText;
    private ProgressBar totalProgressBar;
    private ExtendedFloatingActionButton addBtn;
    private ArrayList<GoalModel> goalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goals);

        recyclerView = findViewById(R.id.goalsRecyclerView);
        totalSavedText = findViewById(R.id.totalSavedText);
        totalProgressBar = findViewById(R.id.totalProgressBar);
        addBtn = findViewById(R.id.addGoalBtn);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        addBtn.setOnClickListener(v -> {
            startActivity(new Intent(GoalsActivity.this, AddGoalActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserGoals();
        calculateTotal();
    }

    private void loadUserGoals() {
        SharedPreferences sharedPref = getSharedPreferences("FinixxyGoals", Context.MODE_PRIVATE);
        Gson gson = new Gson();

        String json = sharedPref.getString("goals_list", null);
        Type type = new TypeToken<ArrayList<GoalModel>>() {}.getType();

        goalList = (json == null) ? new ArrayList<>() : gson.fromJson(json, type);

        GoalsAdapter adapter = new GoalsAdapter(goalList);
        recyclerView.setAdapter(adapter);
    }

    private void calculateTotal() {
        double totalSaved = 0;
        double totalTarget = 0;

        for (GoalModel goal : goalList) {
            totalSaved += goal.getCurrentSaved();
            totalTarget += goal.getTargetAmount();
        }

        totalSavedText.setText("₹" + (int)totalSaved + " / ₹" + (int)totalTarget);

        if (totalTarget > 0) {
            int progress = (int) ((totalSaved / totalTarget) * 100);
            totalProgressBar.setProgress(progress);
        } else {
            totalProgressBar.setProgress(0);
        }
    }
}