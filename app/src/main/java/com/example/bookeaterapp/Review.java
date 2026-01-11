package com.example.bookeaterapp;

import com.google.gson.annotations.SerializedName;

public class Review {
    @SerializedName("id")
    private int reviewId; // Mapea el ReviewId de C#
    @SerializedName("comment")
    private String content;
    private int rating;
    private int bookId;
    private String userName;

    // Constructor para enviar nuevas reseñas
    public Review(int bookId, String content, int rating) {
        this.bookId = bookId;
        this.content = content;
        this.rating = rating;
        this.userName = "AndroidUser";
    }

    public String getContent() { return content; }
    public int getRating() { return rating; }
    public String getUserName() { return userName; }
}
