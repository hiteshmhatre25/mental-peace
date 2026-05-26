package com.example.mentalhealth;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

public class yoga2Activity extends AppCompatActivity {
VideoView V2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yoga2);
        V2=findViewById(R.id.V2);
        V2.setVideoPath("android.resource://" +getPackageName()+"/"+R.raw.yo2);
        MediaController med=new MediaController(this);
        med.setAnchorView(V2);
        V2.setMediaController(med);
        V2.start();
    }
}