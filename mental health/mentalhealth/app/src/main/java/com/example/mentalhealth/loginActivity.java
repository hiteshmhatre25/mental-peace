package com.example.mentalhealth;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class loginActivity extends AppCompatActivity {
       EditText edUsername,edPassword;
    Button btn;
       TextView tv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edUsername = findViewById(R.id.editTextTextPersonName2);
        edPassword = findViewById(R.id.editTextTextPassword);
        btn = findViewById(R.id.button);
        tv = findViewById(R.id.textView4);

        btn.setOnClickListener(v -> {

            String username = edUsername.getText().toString();
            String password = edPassword.getText().toString();
            Database db = new Database(getApplicationContext(), "mentalhealth", null, 1);

            if (username.length() == 0 || password.length() == 0) {
                Toast.makeText(getApplicationContext(), "please fill all details", Toast.LENGTH_SHORT).show();
            } else {
                if (db.login(username, password) == 1) {

                    Toast.makeText(getApplicationContext(), "login success", Toast.LENGTH_SHORT).show();
                    SharedPreferences sharedPreferences = getSharedPreferences("share_prefs", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor= sharedPreferences.edit();
                    editor.putString("username", username);
                    //to save our data with key and value.
                    editor.apply();
                    startActivity(new Intent(loginActivity.this, homeActivity2.class));
                } else {
                    Toast.makeText(getApplicationContext(), "login Invalid username and password", Toast.LENGTH_SHORT).show();
                }
            }
        });
        tv.setOnClickListener(view -> startActivity(new Intent(loginActivity.this, RegisterActivity2.class)));
    }
    }
