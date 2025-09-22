package com.library;

import java.time.LocalDate;

public class Transaction {
    private String bookTitle;
    private String userName;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private boolean returned;
    
    // Constructor
    public Transaction(String bookTitle, String userName, LocalDate issueDate, LocalDate dueDate, boolean returned) {
        this.bookTitle = bookTitle;
        this.userName = userName;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returned = returned;
    }
    
    // Getters
    public String getBookTitle() { return bookTitle; }
    public String getUserName() { return userName; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returned; }
}