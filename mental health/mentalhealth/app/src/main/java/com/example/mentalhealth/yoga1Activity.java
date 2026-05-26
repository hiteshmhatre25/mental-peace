package com.example.mentalhealth;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

public class yoga1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yoga1);
        VideoView vv=findViewById(R.id.vv);
        vv.setVideoPath("android.resource://" +getPackageName()+"/"+R.raw.yo1);
        MediaController med=new MediaController(this);
        med.setAnchorView(vv);
        vv.setMediaController(med);
    }
}