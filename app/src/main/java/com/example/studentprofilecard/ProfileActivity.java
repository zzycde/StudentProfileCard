package com.example.studentprofilecard;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import  android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    private String name, course, year, email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Intent received = getIntent();
        name = received.getStringExtra(MainActivity.EXTRA_NAME);
        course = received.getStringExtra(MainActivity.EXTRA_COURSE);
        year = received.getStringExtra(MainActivity.EXTRA_YEAR);
        email = received.getStringExtra(MainActivity.EXTRA_EMAIL);

        ((TextView) findViewById(R.id.tvName)).setText(name);
        ((TextView) findViewById(R.id.tvCourse)).setText("Course: " + course);
        ((TextView) findViewById(R.id.tvYear)).setText("Year Level: " + year);
        ((TextView) findViewById(R.id.tvEmail)).setText("Email: " + email);

        Button btnEmail = findViewById(R.id.btnEmail);
        Button btnWebsite = findViewById(R.id.btnWebsite);
        Button btnShare = findViewById(R.id.btnShare);
        Button btnBack = findViewById(R.id.btnBack);

        btnEmail.setOnClickListener(v -> {
            Intent mail = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            mail.putExtra(Intent.EXTRA_SUBJECT, "Hello from my profile card");
            startSafely(mail);
        });


        btnWebsite.setOnClickListener(v -> {
            Intent web = new Intent(Intent.ACTION_VIEW, Uri.parse("https://zyeon.carrd.co"));
            startSafely(web);
        });

        btnShare.setOnClickListener(v -> {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_TEXT, name + "-" + course);
            startSafely(Intent.createChooser(send, "Share profile via"));
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void startSafely(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No app found to handle this action", Toast.LENGTH_SHORT).show();
        }
    }
}
