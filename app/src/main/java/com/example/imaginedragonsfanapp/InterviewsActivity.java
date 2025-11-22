package com.example.imaginedragonsfanapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ActivityOptions;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;

public class InterviewsActivity extends AppCompatActivity implements View.OnClickListener{

    private Button[] btnInterviewsArr = new Button[4];
    private Button btnArrowInterviews;
    private VideoView interviewContainer;
    private LinearLayout interviewContent;
    private TextView interviewsTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_interviews);

        init();
    }
    public void init()
    {
        btnArrowInterviews = findViewById(R.id.btnArrowInterviews);
        btnArrowInterviews.setOnClickListener(this);
        int key;
        for(int i = 1; i <= 4; i++) {
            key = getResources().getIdentifier("btnInterview" + i, "id", getPackageName());
            btnInterviewsArr[i - 1] = findViewById(key);
            btnInterviewsArr[i - 1].setOnClickListener(this);
            btnInterviewsArr[i-1].setSoundEffectsEnabled(false);//no default sound when clicked
        }

        //no sound
        btnArrowInterviews.setSoundEffectsEnabled(false);

        interviewContainer = findViewById(R.id.interviewContainer);
        interviewContent = findViewById(R.id.interviewContent);
        interviewsTitle = findViewById(R.id.interviewsTitle);
    }
    public void conn(int key)
    {
        //קישור עבור סרטון וידאו
        String videoPath = "android.resource://" + getPackageName() + "/" + key;
        Uri uri = Uri.parse(videoPath);
        interviewContainer.setVideoURI(uri);

        MediaController mediaController = new MediaController(this);
        interviewContainer.setMediaController(mediaController);
        mediaController.setAnchorView(interviewContainer);

    }

    @Override
    public void onClick(View view) {
        Intent intent = null;
        if(view == btnArrowInterviews) {
            if (interviewContainer.getAlpha() == 1)//video is playing
            {
                hideVideo();
            } else
            {
            intent = new Intent(InterviewsActivity.this, MainActivity.class);
            startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this).toBundle());
            }
            return;
        }
        int key = 0;//default
        if(MusicService.player != null)//music is playing or been stopped
        {
            if(MusicService.player.isPlaying())//music is playing
                MusicService.onPause();
        }
        switch (Integer.parseInt(String.valueOf(view.getTag())))
        {
            case 1:
                key = getResources().getIdentifier("interview1", "raw", getPackageName());
                break;
            case 2:
                key = getResources().getIdentifier("interview2", "raw", getPackageName());
                break;
            case 3:
                key = getResources().getIdentifier("interview3", "raw", getPackageName());
                break;
            case 4:
                key = getResources().getIdentifier("interview4", "raw", getPackageName());
                break;

        }
        conn(key);//connects the wanted interview to the videoView
        showVideo();

    }
    public void showVideo()
    {
        //HIDE
        interviewContent.setVisibility(View.INVISIBLE);
        interviewsTitle.setVisibility(View.INVISIBLE);
        //SHOW
        interviewContainer.setAlpha(1);
        interviewContainer.start();
    }
    public void hideVideo()
    {
        //HIDE
        interviewContent.setVisibility(View.VISIBLE);
        interviewsTitle.setVisibility(View.VISIBLE);
        //SHOW
        interviewContainer.setAlpha(0);
        interviewContainer.stopPlayback();
    }
}