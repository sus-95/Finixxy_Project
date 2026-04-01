package com.finixxy.finixxy;

public class GoalModel {
    private String title;
    private double targetAmount;
    private double currentSaved;
    private long daysLeft;
    private float dailySaving;

    public GoalModel(String title, double targetAmount, double currentSaved, long daysLeft, float dailySaving) {
        this.title = title;
        this.targetAmount = targetAmount;
        this.currentSaved = currentSaved;
        this.daysLeft = daysLeft;
        this.dailySaving = dailySaving;
    }

    public String getTitle() { return title; }
    public double getTargetAmount() { return targetAmount; }
    public double getCurrentSaved() { return currentSaved; }
    public long getDaysLeft() { return daysLeft; }
    public float getDailySaving() { return dailySaving; }
}