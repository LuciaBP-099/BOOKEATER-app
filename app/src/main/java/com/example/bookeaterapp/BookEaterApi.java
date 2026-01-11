package com.example.bookeaterapp;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface BookEaterApi {
    @GET("api/books")
    Call<List<Book>> getBooks(@Header("ApiKey") String apiKey);

    @GET("api/reviews/{bookId}")
    Call<List<Review>> getReviews(@Path("bookId") int bookId, @Header("ApiKey") String apiKey);

    @POST("api/reviews")
    Call<Void> postReview(@Body Review review, @Header("ApiKey") String apiKey);
}