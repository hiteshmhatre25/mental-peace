package com.example.mentalhealth;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

public class yoga4Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yoga4);
        VideoView V4=findViewById(R.id.V4);
        V4.setVideoPath("android.resource://" +getPackageName()+"/"+R.raw.yo4);
        MediaController med=new MediaController(this);
        med.setAnchorView(V4);
        V4.setMediaController(med);
    }
}