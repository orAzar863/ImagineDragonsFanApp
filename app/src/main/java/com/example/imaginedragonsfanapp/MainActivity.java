package com.example.imaginedragonsfanapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.ActivityOptions;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.material.navigation.NavigationView;

import java.util.Objects;
import java.util.Random;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener,
        View.OnClickListener {

    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle actionBarDrawerToggle;

    private final Button[] btnArr = new Button[6];
    private Animation nod, fadeIn, fadeOut;
    private ImageView bandImage;

    private TextView popMessage;
    private Button popButton;

    private boolean firstTime;

    static QuoteManager manager;
    private int lastNumQuote;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        init();
        manager = new QuoteManager();
        manager.initQuote();

        actionBarDrawerToggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.open_menu, R.string.close_menu);
        actionBarDrawerToggle.syncState();
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
        drawerLayout.addDrawerListener(actionBarDrawerToggle);

        fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        fadeIn.setFillAfter(true);
        fadeOut = AnimationUtils.loadAnimation(this, R.anim.fade_out);
        fadeOut.setFillAfter(true);

        nod = AnimationUtils.loadAnimation(this, R.anim.nod);

        SharedPreferences sh = getSharedPreferences("firstTime", MODE_PRIVATE);
        SharedPreferences.Editor editor = sh.edit();

        firstTime = sh.getBoolean("firstTime", true);
        editor.putBoolean("firstTime", firstTime);
        editor.apply();
    }

    public void init() {
        drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView = findViewById(R.id.navigationView);
        popMessage = findViewById(R.id.popMessage);
        bandImage = findViewById(R.id.bandImage);
        bandImage.setSoundEffectsEnabled(false);
        bandImage.setOnClickListener(this);
        //buttons
        btnArr[0] = findViewById(R.id.btnBand);
        btnArr[1] = findViewById(R.id.btnShows);
        btnArr[2] = findViewById(R.id.btnInterviews);
        btnArr[3] = findViewById(R.id.btnQuotes);
        btnArr[4] = findViewById(R.id.btnKindness);
        btnArr[5] = findViewById(R.id.btnMusic);
        popButton = findViewById(R.id.popButton);

        for (Button button : btnArr) {
            button.setOnClickListener(this);
            button.setSoundEffectsEnabled(false);
        }
        popButton.setOnClickListener(this);
        navigationView.setNavigationItemSelectedListener(this);

        popButton.setSoundEffectsEnabled(false);
        popMessage.setVisibility(View.INVISIBLE);
        popButton.setVisibility(View.INVISIBLE);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Intent intent;
        int itemId = item.getItemId();
        if (itemId == R.id.homeCat) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else if (itemId == R.id.trueFan) {
            drawerLayout.closeDrawer(GravityCompat.START);
            if (firstTime) {
                intent = new Intent(MainActivity.this, TrueFan.class);
            } else {
                intent = new Intent(MainActivity.this, FanTrivia.class);
            }
            startActivity(intent);
        } else if (itemId == R.id.learnMore) {
            drawerLayout.closeDrawer(GravityCompat.START);
            intent = new Intent(MainActivity.this, LearnMore.class);
            startActivity(intent);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onClick(View view) {
        if (view == popButton && view.getAlpha() == 1) {
            closeQuote();
            return;
        } else if (view == popButton) {
            return;
        } else if (view == bandImage) {
            bandImage.startAnimation(nod);
            return;
        }
        Intent intent = null;
        switch (Integer.parseInt(view.getTag().toString())) {
            case 1:
                intent = new Intent(MainActivity.this, TheBand.class);
                break;
            case 2:
                intent = new Intent(MainActivity.this, UpcomingShows.class);
                break;
            case 3:
                intent = new Intent(MainActivity.this, InterviewsActivity.class);
                break;
            case 4:
                showQuote();
                return;
            case 5:
                intent = new Intent(MainActivity.this, Philanthropy.class);
                break;
            case 6:
                intent = new Intent(MainActivity.this, PlayMusic.class);
                break;
        }
        startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this).toBundle());
    }

    public void showQuote() {
        popMessage.startAnimation(fadeIn);
        popButton.startAnimation(fadeIn);
        popButton.setEnabled(true);
        for (int i = 0; i < 4; i++) {
            btnArr[i].startAnimation(fadeOut);
            btnArr[i].setEnabled(false);
        }

        Random rnd = new Random();
        int num = rnd.nextInt(manager.getQuoteArray().length);
        while (num == lastNumQuote) {
            num = rnd.nextInt(manager.getQuoteArray().length);
        }
        lastNumQuote = num;
        popMessage.setText(getString(R.string.quote_format, manager.quoteArray[num].content, manager.quoteArray[num].corelation));
    }

    public void closeQuote() {
        popMessage.startAnimation(fadeOut);
        popButton.startAnimation(fadeOut);
        popButton.setEnabled(false);
        for (int i = 0; i < 4; i++) {
            btnArr[i].startAnimation(fadeIn);
            btnArr[i].setEnabled(true);
        }
    }
}
