package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        String nom = getIntent().getStringExtra("nom");
        String email = getIntent().getStringExtra("email");

        TextView tvName = findViewById(R.id.tvHomeName);
        TextView tvEmail = findViewById(R.id.tvHomeEmail);
        Button btnLogout = findViewById(R.id.buttonLogout);

        tvName.setText("Nom : " + nom);
        tvEmail.setText("Email : " + email);

        btnLogout.setOnClickListener(v -> finish());
    }
}