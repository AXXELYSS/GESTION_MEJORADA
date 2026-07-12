package org.example;

public class BookLoan {
    private String title;
    private int days;

    public BookLoan(String title, int days) {
        this.title = title;
        this.days = days;
    }

    public String getTitle() { return title; }
    public int getDays() { return days; }
}