package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etConfirmPassword;
    Button btnSignUp;
    TextView tvLogin;
    private final String FILE_NAME = "data.json";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.editTextText);
        etEmail = findViewById(R.id.editTextTextEmailAddress);
        etPassword = findViewById(R.id.editTextText2);
        etConfirmPassword = findViewById(R.id.editTextTextPassword);
        btnSignUp = findViewById(R.id.button);
        tvLogin = findViewById(R.id.textView);

        tvLogin.setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));

        btnSignUp.setOnClickListener(v -> {
            if (validateForm()) {
                saveUserToJson(etName.getText().toString(), etEmail.getText().toString(), etPassword.getText().toString());
                Toast.makeText(this, "Compte créé !", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, HomeActivity.class);
                intent.putExtra("nom", etName.getText().toString());
                intent.putExtra("email", etEmail.getText().toString());
                startActivity(intent);
                finish();
            }
        });
    }

    private void saveUserToJson(String name, String email, String password) {
        try {
            JSONArray jsonArray;
            try {
                FileInputStream fis = openFileInput(FILE_NAME);
                byte[] buffer = new byte[fis.available()];
                fis.read(buffer);
                fis.close();
                jsonArray = new JSONArray(new String(buffer, StandardCharsets.UTF_8));
            } catch (Exception e) {
                jsonArray = new JSONArray();
            }

            JSONObject newUser = new JSONObject();
            newUser.put("nom", name);
            newUser.put("email", email);
            newUser.put("password", password);
            jsonArray.put(newUser);

            FileOutputStream fos = openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            fos.write(jsonArray.toString().getBytes(StandardCharsets.UTF_8));
            fos.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private boolean validateForm() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();
        boolean isValid = true;
        if (name.length() < 3) { etName.setError("Min 3 car."); isValid = false; }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) { etEmail.setError("Email invalide"); isValid = false; }
        if (password.length() < 6) { etPassword.setError("Min 6 car."); isValid = false; }
        if (!password.equals(confirmPassword)) { etConfirmPassword.setError("Mots de passe différents"); isValid = false; }
        return isValid;
    }
}