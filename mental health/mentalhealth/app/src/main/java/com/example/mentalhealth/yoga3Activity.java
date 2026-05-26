package com.example.mentalhealth;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

public class yoga3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yoga3);
        VideoView v3=findViewById(R.id.v3);
        v3.setVideoPath("android.resource://" +getPackageName()+"/"+R.raw.yo3);
        MediaController med=new MediaController(this);
        med.setAnchorView(v3);
        v3.setMediaController(med);
    }
}