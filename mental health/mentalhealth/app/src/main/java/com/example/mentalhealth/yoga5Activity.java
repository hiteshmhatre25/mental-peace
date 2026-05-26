package com.example.mentalhealth;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

public class yoga5Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yoga5);
        VideoView v5=findViewById(R.id.v5);
        v5.setVideoPath("android.resource://" +getPackageName()+"/"+R.raw.yo5);
        MediaController med=new MediaController(this);
        med.setAnchorView(v5);
        v5.setMediaController(med);
    }
}