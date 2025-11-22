package com.example.imaginedragonsfanapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BatteryModeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        int percentage = intent.getIntExtra("level",0);//default value is 0
        if(percentage < 20)//less than 20 percent
        {
            if(MusicPlayerActivity.songName != null)//activity was launched already
                MusicPlayerActivity.battryOk.setText("Battery Is Too LOW!");
            //and don't initiate any music!
            if(MusicService.player.isPlaying())
                MusicService.player.pause();//stops the song
        }
        else {
            if(MusicPlayerActivity.songName != null && MusicService.player.isPlaying())//activity was launched already
            {//if the player is still playing, continue playing and if it's not playing, don't enter that if
                //this statement helps to eradicate the situation when the player paused the music and the battery is well
                //A situation where the music will start playing again
                MusicPlayerActivity.battryOk.setText("");
                MusicService.player.start();
                MusicPlayerActivity.updateSeekBar();
            }
        }


    }
}
