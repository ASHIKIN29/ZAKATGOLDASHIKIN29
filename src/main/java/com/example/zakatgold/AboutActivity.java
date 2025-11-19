package com.example.zakatgold;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Find the TextView for the link
        TextView tvLink = findViewById(R.id.tvLink);

        // Set an OnClickListener to open the browser when clicked
        tvLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Replace with your actual GitHub project URL
                String url = "https://github.com/ASHIKIN29/ZAKATGOLDASHIKIN29";
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        // Optional: Add a title to the ActionBar of this activity
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About");
        }
    }
}
