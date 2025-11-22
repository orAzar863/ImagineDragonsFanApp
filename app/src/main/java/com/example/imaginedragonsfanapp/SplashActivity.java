package com.example.imaginedragonsfanapp;

import static com.example.imaginedragonsfanapp.MusicService.CURRENT_SONG;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

public class SplashActivity extends AppCompatActivity {

    private Animation longFadeIn;
    private ImageView imageSplash;
    private SharedPreferencesWrapper spw;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        longFadeIn = AnimationUtils.loadAnimation(this,R.anim.long_fade_in);
        imageSplash = findViewById(R.id.imageSplash);
        imageSplash.startAnimation(longFadeIn);
        spw = SharedPreferencesWrapper.make(this, SharedPreferencesWrapper.Preference.MUSICPLAYER);//get current son status shich was saved
        spw.putString(CURRENT_SONG,null);//current saved song is null
        //if app closed, make currentSong in the service null ↑


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this,MainActivity.class);
                startActivity(intent);
                finish();
            }
        },3000);//3 seconds
    }
}