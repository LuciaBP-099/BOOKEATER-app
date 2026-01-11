package com.example.bookeaterapp;

public class Book {
    private int bookId; // Coincide con tu BookId de C#
    private String title;
    private String author;
    private String genre;
    private double rating;

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public double getRating() { return rating; }
}
