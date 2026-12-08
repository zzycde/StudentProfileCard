package com.example.studentprofilecard;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_NAME = "com.example.profilecard.NAME";
    public static final String EXTRA_COURSE = "com.example.profilecard.COURSE";
    public static final String EXTRA_YEAR = "com.example.profilecard.YEAR";
    public static final String EXTRA_EMAIL = "com.example.profilecard.EMAIL";
    private EditText etName, etCourse, etYear, etEmail;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etCourse = findViewById(R.id.etCourse);
        etYear = findViewById(R.id.etYear);
        etEmail = findViewById(R.id.etEmail);
        Button btnView = findViewById(R.id.btnView);

        btnView.setOnClickListener( View -> {
            String name = etName.getText().toString().trim();
            String course = etCourse.getText().toString().trim();
            String year = etYear.getText().toString().trim();
            String email = etEmail.getText().toString().trim();


            if (name.isEmpty() || course.isEmpty() || year.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            }

            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_COURSE, course);
            intent.putExtra(EXTRA_YEAR, year);
            intent.putExtra(Intent.EXTRA_EMAIL, email);
            startActivity(intent);

        });
    }
}