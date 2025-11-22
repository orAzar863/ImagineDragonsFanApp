package com.example.imaginedragonsfanapp;

import static com.example.imaginedragonsfanapp.MusicPlayerActivity.ConvertToMMSS;
import static com.example.imaginedragonsfanapp.MusicPlayerActivity.endSong;
import static com.example.imaginedragonsfanapp.MusicPlayerActivity.index;
import static com.example.imaginedragonsfanapp.MusicPlayerActivity.songs;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.IBinder;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class MusicService extends Service{

    public static final String CURRENT_SONG = "CURRENT_SONG";
    private SharedPreferencesWrapper spw;
    public static MediaPlayer player;
    public static final String CHANNEL_ID = "Sounds Good!";
    public static final int NOTIFICATION_ID = 101;
    static NotificationManager manager;
    static int currentPos;
    private int key;//gets the number of the song which needs to be played
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        spw = SharedPreferencesWrapper.make(this, SharedPreferencesWrapper.Preference.MUSICPLAYER);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if(player != null)
            player.stop();
        //get the phone percentage for broadcast receiver
        BatteryModeReceiver receiver = new BatteryModeReceiver();
        registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        unregisterReceiver(receiver);
            createNotificationChannel();
            String albumPickedPath = intent.getStringExtra("picked");//"song" + i
            key = getResources().getIdentifier(albumPickedPath, "raw", getPackageName());
            player = MediaPlayer.create(this, key);//song picked
            player.seekTo(currentPos);
            player.start();
            if (MusicPlayerActivity.totalTime != null)//the activity has been generated
                MusicPlayerActivity.totalTime.setText(ConvertToMMSS(player.getDuration() + ""));//set total song time
            MusicPlayerActivity.updateSeekBar();
            spw.putString(CURRENT_SONG, intent.getStringExtra("songName"));//saves current playing song
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mediaPlayer) {

                        nextSong(albumPickedPath);
                }
            });

            Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                    .setSmallIcon(R.drawable.baseline_music_note_24)
                    .setContentTitle(CHANNEL_ID)
                    .setContentText("SONG: " + intent.getStringExtra("songName"))
                    .setOngoing(true).build();
            manager.notify(NOTIFICATION_ID, notification);


        return Service.START_STICKY;//don't want the service to end
    }



    public void nextSong(String albumPickedPath)
    {
        //get the phone percentage for broadcast receiver
        BatteryModeReceiver receiver = new BatteryModeReceiver();
        registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            key = Integer.parseInt(albumPickedPath.substring(4)) + 1;//album + i --> i
            if (key == (songs.size() + 1)) {
                key = 1;
                index = 0;//will be added to index 1 after onCompletion
                //we need to change our index placement when starting from the start
            }
            String newSongName = endSong(key);//next song title
            MusicPlayerActivity.songName.setText(PlayMusic.names.get(key - 1));//new song key
            key = getResources().getIdentifier("song" + key, "raw", getPackageName());
            player = MediaPlayer.create(this, key);//song picked
            player.seekTo(1);//start of song
            player.start();
            if (MusicPlayerActivity.totalTime != null)//the activity has been generated
                MusicPlayerActivity.totalTime.setText(ConvertToMMSS(player.getDuration() + ""));//set total song time
            spw.putString(CURRENT_SONG, newSongName);//saves current playing song

            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mediaPlayer) {
                    String s = albumPickedPath.substring(0, 4) + (Integer.parseInt(albumPickedPath.substring(4)) + 1);
                    nextSong(s);
                }
            });
            index = index + 1;

            MusicPlayerActivity.songName.setText(PlayMusic.names.get(index - 1) + "");//change to right song name
            Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                    .setSmallIcon(R.drawable.baseline_music_note_24)
                    .setContentTitle(CHANNEL_ID)
                    .setContentText("SONG: " + newSongName)
                    .setOngoing(true).build();
            manager.notify(NOTIFICATION_ID, notification);
        }


        @Override
        public void onDestroy(){
            player.stop();
            player.release();
            player = null;
            manager.cancel(NOTIFICATION_ID);//cancel notification
        }
        public static void onStop()
        {
            player.stop();
            currentPos = 1;
        }
        public static void onPause(){
            player.pause();
            currentPos = player.getCurrentPosition();
            manager.cancel(NOTIFICATION_ID);//cancel notification
        }
    public void createNotificationChannel()
    {
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
        {
            NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID,"name",NotificationManager.IMPORTANCE_DEFAULT);

            manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(notificationChannel);
        }
    }
    }

