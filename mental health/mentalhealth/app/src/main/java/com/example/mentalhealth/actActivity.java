package com.example.mentalhealth;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class actActivity extends AppCompatActivity {
private EditText nameText;
private Button button;
private String name;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_act);
        nameText=findViewById(R.id.mname);
        button=findViewById(R.id.button18);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendData();
            }
        });
    }
    public void sendData()
    {
        name=nameText.getText().toString().trim();
        Intent i=new Intent(actActivity.this,secondActivity.class);
        i.putExtra(secondActivity.NAME,name);
        startActivity(i);
    }

}