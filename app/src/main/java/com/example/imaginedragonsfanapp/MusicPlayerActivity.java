package com.example.imaginedragonsfanapp;

import static com.example.imaginedragonsfanapp.MusicService.CURRENT_SONG;
import static com.example.imaginedragonsfanapp.MusicService.player;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class MusicPlayerActivity extends AppCompatActivity implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    private SharedPreferencesWrapper spw;
    static SeekBar seekBar;
    static TextView songName, currentTime, totalTime, battryOk;
    private ImageView btnNext, btnPrevious, musicNote;
    static ImageView playPause;
    boolean isPlaying = true;
    static int index = 0;
    static ArrayList<AudioModel> songs;
    private Animation musicAnimation;

    static Handler mHandler;
    static Runnable runnable;
    private BatteryModeReceiver receiver;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_player);

        init();
        spw = SharedPreferencesWrapper.make(getApplicationContext(), SharedPreferencesWrapper.Preference.MUSICPLAYER);
        mHandler = new Handler();
        //get the battery percentage to determine whether to play music
        receiver = new BatteryModeReceiver();
        registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        updateSeekBar();


        musicAnimation = AnimationUtils.loadAnimation(this,R.anim.music_movement);
        musicNote.startAnimation(musicAnimation);
        songs = PlayMusic.getSongs();//get the songs from PlayMusicActivity
    }

    public void init()
    {
        playPause = findViewById(R.id.pausePlay);
        playPause.setOnClickListener(this);
        btnNext = findViewById(R.id.next);
        btnNext.setOnClickListener(this);
        btnPrevious = findViewById(R.id.previous);
        btnPrevious.setOnClickListener(this);
        battryOk = findViewById(R.id.batteryOk);

        songName = findViewById(R.id.songTitle);
        songName.setText(getIntent().getStringExtra("songName"));
        currentTime = findViewById(R.id.currentTime);

        totalTime = findViewById(R.id.totalTime);
        totalTime.setText(ConvertToMMSS(player.getDuration()+""));//when generates the activity with a song
        musicNote = findViewById(R.id.musicNote);

        seekBar = findViewById(R.id.seekbar);
        seekBar.setOnSeekBarChangeListener(this);
        seekBar.setMax(player.getDuration());
        seekBar.setProgress(player.getCurrentPosition());
        // no sound
        playPause.setSoundEffectsEnabled(false);//no default sound when clicked
        btnNext.setSoundEffectsEnabled(false);//no default sound when clicked
        btnPrevious.setSoundEffectsEnabled(false);//no default sound when clicked
    }



    @Override
    public void onClick(View view) {
        Intent serviceIntent = getIntent().getParcelableExtra("serviceIntent");
            if(view == playPause)
            {
                spw.putString(CURRENT_SONG,songs.get(index-1).getTitle());//get the right song from the array, index - 1
                //isPlaying is in order to be able to pause the song and play it again
                if(isPlaying)//service is running
                {
                    MusicService.onPause();
                    playPause.setImageResource(R.drawable.ic_baseline_play_arrow_24);
                    isPlaying = false;
                    musicNote.clearAnimation();//stop the animation
                }
                else
                {
                    serviceIntent.putExtra("picked","song" + index);
                    serviceIntent.putExtra("songName",songs.get(index-1).getTitle());
                    startService(serviceIntent);//checks the battery as well
                    playPause.setImageResource(R.drawable.ic_baseline_pause_circle_outline_24);
                    isPlaying = true;
                    musicNote.startAnimation(musicAnimation);//start the animation again
                }
            }
        else if(view == btnNext)
            {
                seekBar.setProgress(0);
                MusicService.onStop();//מאפס את השיר לתחילתו מבחינת מקום בשיר ואת הניגון שלו
                if((index+1) != (songs.size()+1))//last song in array
                    index=index+1;
                else
                    index = 1;
                serviceIntent.putExtra("picked","song" + index);//new song index --> say which song will be played
                serviceIntent.putExtra("songName",songs.get(index-1).getTitle());
                //this is for spw ↑
                playPause.setImageResource(R.drawable.ic_baseline_pause_circle_outline_24);
                startService(serviceIntent);
                songName.setText(songs.get(index-1).getTitle());
                musicNote.startAnimation(musicAnimation);//start animation from the start
            }
        else if(view == btnPrevious)
        {
            seekBar.setProgress(0);
            MusicService.onStop();//מאפס את השיר לתחילתו מבחינת מקום בשיר ואת הניגון שלו
            if(index-1 != 0)
                index--;
            else
                index = 1;//starts with the first song and not the last one
            serviceIntent.putExtra("picked","song" + index);//new song index --> say which song will be played
            serviceIntent.putExtra("songName",songs.get(index-1).getTitle());
            //this is for spw ↑
            playPause.setImageResource(R.drawable.ic_baseline_pause_circle_outline_24);
            startService(serviceIntent);
            songName.setText(songs.get(index-1).getTitle());
            musicNote.startAnimation(musicAnimation);//start animation from the start
        }
    }
    public static void updateSeekBar() {

        if(seekBar != null)//not the first to be played as the activity wasn't created
            //yet and the seekbar is null
        {
            seekBar.setProgress(player.getCurrentPosition());
            if (player.isPlaying()) {
                runnable = new Runnable() {
                    @Override
                    public void run() {
                        updateSeekBar();
                        currentTime.setText(ConvertToMMSS(player.getCurrentPosition() + ""));//update current song time
                    }
                };
                mHandler.postDelayed(runnable, 1000);
            }
        }
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
        if(player.isPlaying() && b)//is playing and user changed the placement
        {
            player.seekTo(i);
            seekBar.setProgress(i);
            seekBar.setMax(player.getDuration());
        }

    }

    @Override
    protected void onStop() {
        super.onStop();

    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }
    public static String ConvertToMMSS(String duration)
    {
            Long millis = Long.parseLong(duration);
            return String.format("%02d:%02d",
                    TimeUnit.MILLISECONDS.toMinutes(millis) % TimeUnit.HOURS.toMinutes(1),
                    TimeUnit.MILLISECONDS.toSeconds(millis) % TimeUnit.MINUTES.toSeconds(1));
    }
    public static String endSong(int key)
    {
        seekBar.setProgress(0);
        return songs.get(key - 1).getTitle();//next song title
    }
}