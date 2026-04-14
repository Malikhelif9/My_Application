package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etEmail = findViewById(R.id.emailLogin);
        EditText etPassword = findViewById(R.id.passwordLogin);
        Button btnLogin = findViewById(R.id.buttonLogin);
        TextView tvSignUp = findViewById(R.id.tvBackToSignUp);

        tvSignUp.setOnClickListener(v -> finish());

        btnLogin.setOnClickListener(v -> {
            try {
                FileInputStream fis = openFileInput("data.json");
                byte[] buffer = new byte[fis.available()];
                fis.read(buffer);
                fis.close();
                JSONArray array = new JSONArray(new String(buffer, StandardCharsets.UTF_8));

                boolean found = false;
                for (int i = 0; i < array.length(); i++) {
                    JSONObject user = array.getJSONObject(i);
                    if (user.getString("email").equals(etEmail.getText().toString()) &&
                            user.getString("password").equals(etPassword.getText().toString())) {
                        found = true;
                        Intent intent = new Intent(this, HomeActivity.class);
                        intent.putExtra("nom", user.getString("nom"));
                        intent.putExtra("email", user.getString("email"));
                        startActivity(intent);
                        finish();
                        break;
                    }
                }
                if (!found) Toast.makeText(this, "Compte inconnu", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Aucun utilisateur inscrit", Toast.LENGTH_SHORT).show();
            }
        });
    }
}