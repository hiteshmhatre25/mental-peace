package com.example.mentalhealth;

import static android.opengl.ETC1.isValid;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class

RegisterActivity2 extends AppCompatActivity {
    EditText edUsername,edEmail,edPassword,edconfirm;
    Button btn;
    TextView tv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register2);


        edUsername = findViewById(R.id.editRegUser);
        edEmail = findViewById(R.id.RegEmail);
        edPassword = findViewById(R.id.editTextRegPassword2);
        edconfirm= findViewById(R.id.editTextRegConfirmPassword3);
        btn = findViewById(R.id.buttonRegister);
        tv = findViewById(R.id.textViewExitingUser);
        tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RegisterActivity2.this,loginActivity.class));

            }
        });
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edUsername.getText().toString();
                String email = edEmail.getText().toString();
                String password = edPassword.getText().toString();
                String confirm = edconfirm.getText().toString();
                Database db= new Database(getApplicationContext(),"mentalhealth",null,1);
                if (username.length() == 0 || password.length() == 0) {

                    Toast.makeText(getApplicationContext(), "please fill all details", Toast.LENGTH_SHORT).show();
                } else {
                    if (password.compareTo(confirm) == 0) {
                        if(isvalid(password)) {
                            db.register(username, email, password);
                            Toast.makeText(getApplicationContext(), "Record Inserted", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(RegisterActivity2.this, loginActivity.class));
                        }
                        else{
                            Toast.makeText(getApplicationContext(), "password must contain at least 8 characters,having letter,digit and special symbol", Toast.LENGTH_SHORT).show();
                        }
                            Toast.makeText(getApplicationContext(), "password and confirm message didn't match", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });
        }
        public static boolean isvalid(String passwordhere) {
            int f1 = 0, f2 = 0, f3 = 0;
            if (passwordhere.length() < 8) {
                return false;
            } else {
                for (int p = 0; p < passwordhere.length(); p++) {
                    if (Character.isLetter(passwordhere.charAt(p))) {
                        f1 = 1;
                    }
                }
                for (int r = 0; r < passwordhere.length(); r++) {
                    if (Character.isDigit(passwordhere.charAt(r))) {
                        f2 = 1;
                    }
                }
                for (int s = 0; s < passwordhere.length(); s++) {
                    char c = passwordhere.charAt(s);
                        if (c >= 33 && c <= 46 || c == 64) {
                            f3 = 1;
                        }
                    }
                    if (f1 == 1 && f2 == 1 && f3 == 1)
                        return true;
                    return false;
                }
            }
        }