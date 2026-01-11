package com.example.bookeaterapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import retrofit2.*;
import retrofit2.converter.gson.GsonConverterFactory;

public class BookDetailActivity extends AppCompatActivity {
    private int bookId;
    private BookEaterApi api;
    private TextView tvReviews;
    private final String API_KEY = "SecretKey";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        bookId = getIntent().getIntExtra("BOOK_ID", -1);
        TextView tvTitle = findViewById(R.id.detailTitle);
        tvTitle.setText(getIntent().getStringExtra("TITLE"));
        tvReviews = findViewById(R.id.detailDescription);

        Button btnOpenReview = findViewById(R.id.btnOpenReview);
        Button btnBack = findViewById(R.id.btnBack);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://bookeater-g2f5bubzgjapg2he.germanywestcentral-01.azurewebsites.net/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        api = retrofit.create(BookEaterApi.class);

        loadReviews();

        btnOpenReview.setOnClickListener(v -> showReviewDialog());

        btnBack.setOnClickListener(v -> finish());
    }

    private void showReviewDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_review, null);
        builder.setView(dialogView);

        RatingBar rb = dialogView.findViewById(R.id.dialogRatingBar);
        EditText et = dialogView.findViewById(R.id.dialogReviewText);

        builder.setPositiveButton("SUBMIT", (dialog, which) -> {
            String comment = et.getText().toString();
            int rating = (int) rb.getRating();
            if(!comment.isEmpty() && rating > 0) {
                submitReview(comment, rating);
            } else {
                Toast.makeText(this, "Please provide rating and comment", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("CANCEL", null);
        builder.show();
    }

    private void loadReviews() {
        api.getReviews(bookId, API_KEY).enqueue(new Callback<List<Review>>() {
            @Override
            public void onResponse(Call<List<Review>> call, Response<List<Review>> response) {
                if(response.isSuccessful() && response.body() != null) {
                    StringBuilder sb = new StringBuilder();
                    for(Review r : response.body()) {
                        sb.append("⭐ ").append(r.getRating()).append("/5 by ")
                                .append(r.getUserName()).append("\n")
                                .append(r.getContent()).append("\n")
                                .append("__________________\n\n");
                    }
                    tvReviews.setText(sb.length() > 0 ? sb.toString() : "No reviews found.");
                }
            }
            @Override public void onFailure(Call<List<Review>> call, Throwable t) {}
        });
    }

    private void submitReview(String msg, int stars) {
        api.postReview(new Review(bookId, msg, stars), API_KEY).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if(response.isSuccessful()) {
                    Toast.makeText(BookDetailActivity.this, "Review posted!", Toast.LENGTH_SHORT).show();
                    loadReviews();
                }
            }
            @Override public void onFailure(Call<Void> call, Throwable t) {}
        });
    }
}