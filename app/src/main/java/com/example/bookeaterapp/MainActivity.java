package com.example.bookeaterapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    private BookAdapter adapter;
    private BookEaterApi api;
    private final String API_KEY = "SecretKey";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("BookEater Explorer");
        }

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new BookAdapter(new ArrayList<>(), book -> {
            Intent i = new Intent(this, BookDetailActivity.class);
            i.putExtra("BOOK_ID", book.getBookId());
            i.putExtra("TITLE", book.getTitle());
            startActivity(i);
        });
        rv.setAdapter(adapter);

        SearchView searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }
            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return true;
            }
        });

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://bookeater-g2f5bubzgjapg2he.germanywestcentral-01.azurewebsites.net/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        api = retrofit.create(BookEaterApi.class);

        loadBooks();
    }

    private void loadBooks() {
        api.getBooks(API_KEY).enqueue(new Callback<List<Book>>() {
            @Override
            public void onResponse(Call<List<Book>> call, Response<List<Book>> response) {
                if(response.isSuccessful() && response.body() != null) {
                    adapter.setBooks(response.body());
                }
            }
            @Override public void onFailure(Call<List<Book>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Network Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}