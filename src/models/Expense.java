package models;

public class Expense {
    public int userId;
    public double amount;
    public String category;
    public String description;
    public String date;

    public Expense(int userId, double amount, String category, String description, String date) {
        this.userId = userId;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
    }
}