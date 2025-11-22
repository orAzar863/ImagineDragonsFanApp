package com.example.imaginedragonsfanapp;

import static com.example.imaginedragonsfanapp.MusicService.CURRENT_SONG;
import static com.example.imaginedragonsfanapp.MusicService.currentPos;
import static com.example.imaginedragonsfanapp.MusicService.player;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MusicListAdapter extends RecyclerView.Adapter<MusicListAdapter.ViewHolder> {

    private SharedPreferencesWrapper musicPlayerSpw;
    private ArrayList<AudioModel> songs;
    private ArrayList<String> names;//get the songs in regular order by name
    private Context context;



    public void setFilteredList(ArrayList<AudioModel> filteredList) {
        this.songs = filteredList;//show the filtered list
        notifyDataSetChanged();
    }


    public MusicListAdapter(ArrayList<AudioModel> songs, Context context) {
        this.songs = songs;
        this.names = PlayMusic.getNames();
        this.context = context;
        this.musicPlayerSpw = SharedPreferencesWrapper.make(this.context, SharedPreferencesWrapper.Preference.MUSICPLAYER);
    }

    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_item, parent, false);

        return new MusicListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {

        holder.textView.setText(songs.get(position).getTitle());//songData.getTitle()
        Animation animation = AnimationUtils.loadAnimation(holder.itemView.getContext(), R.anim.fade_in);
        holder.itemView.startAnimation(animation);
        int key = songs.get(position).getAlbumImagePath();
        holder.button.setSoundEffectsEnabled(false);//no default sound when clicked
        holder.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Context context = view.getContext();
                Intent serviceIntent = new Intent(context, MusicService.class);

                // BEFORE making new Intent
                String currSong = musicPlayerSpw.getString(CURRENT_SONG, "undefined");
                 if (currSong.toLowerCase().equals(holder.textView.getText().toString().toLowerCase()) )// song is already playing (or it ended)
                 {
                     Intent intent = new Intent(context, MusicPlayerActivity.class);
                     intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);//in order to move between the adapter to other activity via intent
                     intent.putExtra("songName", songs.get(position).getTitle());
                     serviceIntent.putExtra("picked", songs.get(position).getPath());//know what to play
                     intent.putExtra("serviceIntent",serviceIntent);
                     context.startActivity(intent);//just move without changing a song
                         currentPos = player.getCurrentPosition();//update the position
                         player.seekTo(currentPos);//seek to the right position in the song
                         player.start();

                     return;//don't continue
                 }
                 if(player != null)//not the first song playing
                     currentPos = 0;
                 int filteredIndex = filteredIndex(songs.get(position).getTitle());
                    MusicPlayerActivity.index = filteredIndex+1;
                     Intent intent = new Intent(context, MusicPlayerActivity.class);
                     intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);//in order to move between the adapter to other activity via intent
                     intent.putExtra("songName", names.get(filteredIndex));
                     intent.putExtra("serviceIntent", serviceIntent);


                     musicPlayerSpw.putString(CURRENT_SONG, names.get(filteredIndex));//update the running song
                     serviceIntent.putExtra("picked", "song" + (filteredIndex+1));
                     serviceIntent.putExtra("songName", names.get(filteredIndex));
                     context.startService(serviceIntent);
                     context.startActivity(intent);

            }


        });

        holder.imageView.setImageResource(key);

        String currentSong = musicPlayerSpw.getString(CURRENT_SONG, "undefined");
        if (songs.get(position).getTitle().toLowerCase().equals(currentSong.toLowerCase())) {
            holder.textView.setTextColor(Color.RED);
        }
        else
            holder.textView.setTextColor(Color.BLACK);
    }


    @Override
    public int getItemCount() {
        return songs.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView textView;
        ImageView imageView;
        Button button;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textView = itemView.findViewById(R.id.recyclerTextView);
            imageView = itemView.findViewById(R.id.recyclerImageView);
            button = itemView.findViewById(R.id.recyclerButton);


        }
    }
    public int filteredIndex(String filteredSong)
    {
        ArrayList<String> names = PlayMusic.getNames();//get the songs in regular order by name
        for (int i = 0;i < names.size(); i++)
        {
            if(filteredSong == names.get(i))
                return i;//the index in the regular song list
        }
        return 1;//never here
    }

}
