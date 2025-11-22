package com.example.imaginedragonsfanapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;

public class LearnMore extends AppCompatActivity implements View.OnClickListener{

    private ListView listView;
    private Button btnArrowLearnMore;
    private ArrayList<String> list1;
    private ArrayList<String> urls;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learn_more);

        init();
        urls = new ArrayList<String>(Arrays.asList(
                "https://www.imaginedragonsmusic.com/#/",
                "https://en.wikipedia.org/wiki/Imagine_Dragons",
                "https://twitter.com/imaginedragons",
                "https://www.youtube.com/channel/UCT9zcQNlyht7fRlcjmflRSA",
                "https://www.instagram.com/imaginedragons/",
                "https://www.facebook.com/ImagineDragons/",
                "https://trf.org/",
                "https://www.aceshowbiz.com/celebrity/imagine_dragons/awards.html",
                "https://genius.com/artists/Imagine-dragons",
                "https://www.instagram.com/imagine_dragons__fans/",
                "https://twitter.com/idragonsdaily",
                "https://en.wikipedia.org/wiki/Dan_Reynolds",
                "https://en.wikipedia.org/wiki/Daniel_Platzman",
                "https://en.wikipedia.org/wiki/Wayne_Sermon",
                "https://en.wikipedia.org/wiki/Ben_McKee"
        ));
        list1 = new ArrayList<String>(Arrays.asList(
                "Imagine Dragons HomePage",
                "Imagine Dragons - Wikipedia",
                "Twitter",
                "Youtube",
                "Instagram",
                "Facebook",
                "Tyler Robinson Foundation",
                "Awards And Nominations",
                "Songs Lyrics",
                "Fan Page - Instagram",
                "Imagine Dragons Daily - Twitter",
                "Dan Reynolds",
                "Daniel Platzman",
                "Daniel Wayne Sermon",
                "Ben McKee"
                ));


        ArrayAdapter adapter1 = new ArrayAdapter(this,android.R.layout.simple_list_item_1,list1);
        listView.setAdapter(adapter1);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(LearnMore.this,"Entering : " + list1.get(i),Toast.LENGTH_SHORT).show();

                    Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(urls.get(i)));
                    startActivity(webIntent);


            }
        });
    }
    public void init()
    {
        btnArrowLearnMore = findViewById(R.id.btnArrowLearnMore);
        int key;
        //link the lists to the xml
        listView = findViewById(R.id.listView1);

        //listener
        btnArrowLearnMore.setOnClickListener(this);

        //no sound
        btnArrowLearnMore.setSoundEffectsEnabled(false);
    }

    @Override
    public void onClick(View view) {
            Intent intent = new Intent(LearnMore.this, MainActivity.class);
            startActivity(intent);

    }
}