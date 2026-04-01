package com.finixxy.finixxy;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class InsightsActivity extends AppCompatActivity {

    private PieChart pieChart;
    private RecyclerView recyclerView;
    private SharedPreferences prefs;
    private ArrayList<Transaction> transactionList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insights);

        pieChart = findViewById(R.id.spendingPieChart);
        recyclerView = findViewById(R.id.categoryRecyclerView);
        prefs = getSharedPreferences("FinixxyPrefs", MODE_PRIVATE);

        loadData();
        setupPieChart();
        setupRecyclerView();
    }

    private void loadData() {
        String json = prefs.getString("transactions", null);
        if (json != null) {
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<Transaction>>(){}.getType();
            transactionList = gson.fromJson(json, type);
        } else {
            transactionList = new ArrayList<>();
        }
    }

    private void setupPieChart() {
        if (transactionList == null || transactionList.isEmpty()) {
            pieChart.setNoDataText("No data available");
            return;
        }

        ArrayList<PieEntry> entries = new ArrayList<>();
        HashMap<String, Float> categoryMap = new HashMap<>();
        float totalSpent = 0;

        for (Transaction t : transactionList) {
            if (t.getType().equalsIgnoreCase("Expense")) {
                float amt = t.getAmount();
                categoryMap.put(t.getCategory(), categoryMap.getOrDefault(t.getCategory(), 0f) + amt);
                totalSpent += amt;
            }
        }

        for (Map.Entry<String, Float> entry : categoryMap.entrySet()) {
            entries.add(new PieEntry(entry.getValue(), entry.getKey()));
        }

        PieDataSet dataSet = new PieDataSet(entries, "");
        int[] colors = {Color.parseColor("#7F5AF0"), Color.parseColor("#2CB67D"),
                Color.parseColor("#FF8906"), Color.parseColor("#3DA9FC")};
        dataSet.setColors(colors);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(12f);

        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.setHoleRadius(68f);
        pieChart.setHoleColor(Color.TRANSPARENT);
        pieChart.setDrawEntryLabels(false);
        pieChart.getDescription().setEnabled(false);
        pieChart.getLegend().setEnabled(false);
        pieChart.setCenterText("Total Spent\n₹" + String.format(Locale.getDefault(), "%.0f", totalSpent));
        pieChart.setCenterTextSize(18f);
        pieChart.animateY(1000);
        pieChart.invalidate();
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ArrayList<CategoryModel> displayList = new ArrayList<>();
        HashMap<String, Float> categoryMap = new HashMap<>();

        for (Transaction t : transactionList) {
            if (t.getType().equalsIgnoreCase("Expense")) {
                categoryMap.put(t.getCategory(), categoryMap.getOrDefault(t.getCategory(), 0f) + t.getAmount());
            }
        }

        for (Map.Entry<String, Float> entry : categoryMap.entrySet()) {
            displayList.add(new CategoryModel(entry.getKey(), Math.round(entry.getValue())));
        }

        CategoryAdapter adapter = new CategoryAdapter(displayList);
        recyclerView.setAdapter(adapter);
    }
}