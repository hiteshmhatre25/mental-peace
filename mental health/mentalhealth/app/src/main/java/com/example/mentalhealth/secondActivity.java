package com.example.mentalhealth;

import static com.example.mentalhealth.R.id.mname;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class secondActivity extends AppCompatActivity {
public static final String NAME="NAME";
private TextView nameText;
private String name;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        nameText =findViewById(R.id.mname);

        Intent i =getIntent();
        name=i.getStringExtra(NAME);
        nameText.setText("hii!"+name);

    }
}