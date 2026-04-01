package com.finixxy.finixxy;

public class Transaction {

    private String type;
    private int amount;
    private String category;

    public Transaction(String type, int amount, String category) {
        this.type = type;
        this.amount = amount;
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }
}