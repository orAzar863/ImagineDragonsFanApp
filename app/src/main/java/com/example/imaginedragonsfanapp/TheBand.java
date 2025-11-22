package com.example.imaginedragonsfanapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;

public class TheBand extends AppCompatActivity implements View.OnClickListener{

    private ScrollView svTheBand;
    private Button btnReturnTheBand, btnArrowTheBand;
    private Button[] scrollers = new Button[4];//scrollers buttons
    private ImageView[] theBandImages = new ImageView[9];//activity images

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_the_band);

        init();
    }
    public void init()
    {
        btnReturnTheBand = findViewById(R.id.btnReturnTheBand);
        btnArrowTheBand = findViewById(R.id.btnArrowTheBand);
        svTheBand = findViewById(R.id.svTheBand);

        //listener
        btnReturnTheBand.setOnClickListener(this);
        btnArrowTheBand.setOnClickListener(this);

        int key;
        //scrollers
        //findView + click listener + no default sound
        for(int i = 1; i <= scrollers.length; i++) {
            key = getResources().getIdentifier("btnScroll" + i,"id",getPackageName());
            scrollers[i-1] = findViewById(key);
            scrollers[i-1].setOnClickListener(this);
            scrollers[i-1].setSoundEffectsEnabled(false);//no default sound when clicked
        }

        //images
        //findView + setImageResource
        for(int i = 1; i <= theBandImages.length; i++)
        {
            key = getResources().getIdentifier("bandImage" + i,"id",getPackageName());
            theBandImages[i-1] = findViewById(key);
            key = getResources().getIdentifier("band_activity_image" + i,"drawable",getPackageName());
            theBandImages[i-1].setImageResource(key);//setting the right images
        }

        //no sound
        btnArrowTheBand.setSoundEffectsEnabled(false);
        btnReturnTheBand.setSoundEffectsEnabled(false);
    }

    @Override
    public void onClick(View view) {
        Intent intent = null;
        if(view == btnReturnTheBand || view == btnArrowTheBand)
        {
            intent = new Intent(TheBand.this,MainActivity.class);
            startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this).toBundle());
            return;//in order to not continue to the switch
        }
        switch(view.getTag().toString())//what scroller has been clicked
        {
            case "1":
                svTheBand.scrollTo(0,370);
                break;
            case "2":
                svTheBand.scrollTo(0,1950);
                break;
            default:
                svTheBand.scrollTo(0,9000);
        }
    }
}