package com.example.imaginedragonsfanapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ActivityOptions;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class PlayMusic extends AppCompatActivity implements View.OnClickListener{
     private static ArrayList<AudioModel> songs;
     static ArrayList<String> names;
    private Button btnArrowPlayMusic;
    private TextView mic;
    private int REQUEST_MIC_CODE = 10;

    private MusicListAdapter musicListAdapter;
    private SearchView searchView;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_play_music);
        songs = new ArrayList<AudioModel>();
        names = new ArrayList<String>();

        init();
        buildList(songs);
        if(songs.size() == 0)
        {
// TODO: 25/01/2023
        }
        else
        {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        //number of items in songs controlls how many items in recycler view ↓
            musicListAdapter = new MusicListAdapter(songs,getApplicationContext());
        recyclerView.setAdapter(musicListAdapter);
        }
    }
    public void init()
    {
        btnArrowPlayMusic = findViewById(R.id.btnArrowPlayMusic);

        btnArrowPlayMusic.setOnClickListener(this);

        searchView = findViewById(R.id.searchView);

        mic = findViewById(R.id.mic);
        mic.setOnClickListener(this);

        //no sound
        btnArrowPlayMusic.setSoundEffectsEnabled(false);//no default sound when clicked

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });

        recyclerView = findViewById(R.id.recycler1);

    }
    public void buildList(ArrayList<AudioModel> songs)
    {
        names.add("Believer");
        names.add("Radioactive");
        names.add("Bad Liar");
        names.add("Natural");
        names.add("Demons");
        names.add("Thunder");
        names.add("Whatever It Takes");
        names.add("I Bet My Life");
        names.add("Zero");
        names.add("On Top Of The World");
        names.add("It's Time");
        names.add("Shots");
        names.add("Enemy");
        names.add("Bones");
        names.add("Warriors");
        names.add("Sharks");
        names.add("Wrecked");
        names.add("Next To Me");
        names.add("Cutthroat");
        names.add("Monster");
        names.add("Bleeding Out");
        names.add("Battle Cry");
        names.add("Walking The Wire");
        names.add("Born To Be Yours");
        names.add("Symphony");
        names.add("Follow You");
        names.add("Sucker For Pain");
        names.add("I Don't Like Myself");
        names.add("I'm So Sorry");
        names.add("Friction");
        int key;
        String path;
        for(int i = 1; i< 31; i++) {
            key = getResources().getIdentifier("album" + (i),"drawable",getPackageName());
            path = "song" + i;
            if(i == 28)//same background for one song
                key = getResources().getIdentifier("album25","drawable",getPackageName());
            AudioModel a = new AudioModel(path, names.get(i-1),key);
            songs.add(a);
        }
    }

    @Override
    public void onClick(View view) {
        Intent intent = null;
        if(view == btnArrowPlayMusic)
        {
            intent = new Intent(PlayMusic.this,MainActivity.class);
            startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this).toBundle());
            return;
        }
        PackageManager packageManager = getPackageManager();
        Intent intentRecognize = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);

        if(view == mic && packageManager.resolveActivity(intentRecognize, PackageManager.MATCH_DEFAULT_ONLY) != null)
        {
            Intent intent1 = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            intent1.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            intent1.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US");
            intent1.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now!");

            // Start the intent and wait for the result
            startActivityForResult(intent1, REQUEST_MIC_CODE);
        }
        else
        {//deosn't have the feature available
            Toast.makeText(getApplicationContext(),"Unfortunately, You can't search a song via Speech!",Toast.LENGTH_LONG).show();
        }
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_MIC_CODE && resultCode == RESULT_OK) {
            // Get the speech to text result
            ArrayList<String> result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            String text = result.get(0);

            searchView.clearFocus();
            searchView.setQuery(text, true);
        }
    }

    private void filterList(String text)
    {
        ArrayList<AudioModel> filteredList = new ArrayList<>();
        for(AudioModel audioModel : songs) {
            if (audioModel.getTitle().toLowerCase().contains(text.toLowerCase()))
                filteredList.add(audioModel);
        }
        if(filteredList.isEmpty())
        {
            Snackbar.make(btnArrowPlayMusic,"No Data Found",Snackbar.LENGTH_SHORT).show();
        }
        else
            musicListAdapter.setFilteredList(filteredList);

    }

    public static ArrayList<String> getNames()
    {
        return names;
    }
    public static ArrayList<AudioModel> getSongs()
    {
        return songs;
    }
}