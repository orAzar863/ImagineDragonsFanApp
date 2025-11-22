package com.example.imaginedragonsfanapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class FanTrivia extends AppCompatActivity implements View.OnClickListener {

    private Button btnArrowTrivia, btnStartTrivia, btnLogOut;
    private final Button[] answerArr = new Button[4];
    private TextView bestScore, currentPoints, helloQuestion, country;
    private final ImageView[] hearts = new ImageView[3];
    private SharedPreferences firstTimePreference, user;
    private TriviaManager manager;
    private MediaPlayer media;
    private int highscore = 0;
    private int wrongCounter = 0;
    private static final int REQUEST_GPS_CODE = 22;
    private LinearLayout l;
    Random rnd = new SecureRandom();
    int num;
    DisplayGraphics v;
    DataBaseSqlite db;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fan_trivia);
        l = findViewById(R.id.l);
        v = new DisplayGraphics(getApplicationContext(), true, new String[]{"A True Fan, huh?", "I Doubt It!"});
        l.addView(v);
        init();

        // Request location permissions if not granted
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, REQUEST_GPS_CODE);
        } else {
            showLocation();
        }


        manager = new TriviaManager();
        manager.initGame();
        db = new DataBaseSqlite(getApplicationContext());
        user = getSharedPreferences("userName", MODE_PRIVATE);
        SharedPreferences.Editor userEditor = user.edit();


        firstTimePreference = getSharedPreferences("firstTime", MODE_PRIVATE);
        firstTimePreference.edit().putBoolean("firstTime", false).apply();


        String s = getIntent().getStringExtra("userName");
        if (s == null) {
            helloQuestion.setText("hello " + user.getString("userName", "notFound"));
        } else {
            userEditor.putString("userName", s).apply();
            helloQuestion.setText("hello " + user.getString("userName", "notFound"));
        }

        Cursor cursor = db.getScore(user.getString("userName", "notFound"));
        if (cursor != null && cursor.moveToFirst()) {
            highscore = cursor.getInt(3);
            cursor.close();
        } else {
            highscore = 0;
        }

        bestScore.setText(String.valueOf(highscore));

    }

    public void init() {
        btnArrowTrivia = findViewById(R.id.btnArrowTrivia);
        btnStartTrivia = findViewById(R.id.btnStartTrivia);
        btnLogOut = findViewById(R.id.btnLogOut);
        currentPoints = findViewById(R.id.currentPoints);
        helloQuestion = findViewById(R.id.helloQuestion);
        bestScore = findViewById(R.id.bestScore);
        country = findViewById(R.id.country);

        int key;
        for (int i = 1; i <= answerArr.length; i++) {
            key = getResources().getIdentifier("answer" + i, "id", getPackageName());
            answerArr[i - 1] = findViewById(key);
            answerArr[i - 1].setOnClickListener(this);
            answerArr[i - 1].setVisibility(View.INVISIBLE);
            answerArr[i - 1].setSoundEffectsEnabled(false);
        }
        btnArrowTrivia.setOnClickListener(this);
        btnStartTrivia.setOnClickListener(this);
        btnLogOut.setOnClickListener(this);

        for (int i = 1; i <= hearts.length; i++) {
            key = getResources().getIdentifier("heart" + i, "id", getPackageName());
            hearts[i - 1] = findViewById(key);
            hearts[i - 1].setVisibility(View.INVISIBLE);
        }

        btnArrowTrivia.setSoundEffectsEnabled(false);
        btnStartTrivia.setSoundEffectsEnabled(false);
        currentPoints.setVisibility(View.INVISIBLE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_GPS_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showLocation();
            } else {
                Toast.makeText(this, "Location permission denied.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @SuppressLint("MissingPermission")
    private void showLocation() {
        LocationManager locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        Location location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);

        if (location != null) {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            try {
                List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                if (addresses != null && !addresses.isEmpty()) {
                    String countryName = addresses.get(0).getCountryName();
                    country.setText(countryName);
                } else {
                    Toast.makeText(getApplicationContext(), "Cannot find address", Toast.LENGTH_LONG).show();
                }
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(), "can\'t find your location", Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(getApplicationContext(), "Location not available", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onClick(View view) {
        int viewId = view.getId();

        if (viewId == R.id.btnArrowTrivia) {
            startActivity(new Intent(FanTrivia.this, MainActivity.class));
            return;
        }

        if (viewId == R.id.btnLogOut) {
            logOut();
            return;
        }

        boolean isGameAction = false;
        if (viewId == R.id.btnStartTrivia) {
            isGameAction = true;
            manager.score = 0;
            manager.currentRound = 0;
            wrongCounter = 0;
            uploadTrivia();
            v.setShowText(false);
        } else if (viewId == R.id.answer1) {
            isGameAction = true;
            updateAnswer(1);
        } else if (viewId == R.id.answer2) {
            isGameAction = true;
            updateAnswer(2);
        } else if (viewId == R.id.answer3) {
            isGameAction = true;
            updateAnswer(3);
        } else if (viewId == R.id.answer4) {
            isGameAction = true;
            updateAnswer(4);
        }

        if (isGameAction) {
            if (wrongCounter == 3) {
                wrongCounter = 0;
                v.setText(new String[]{"Better Luck Next Time!"});
                UnUploadTrivia();

                if (manager.score > highscore) {
                    bestScore.setText(String.valueOf(manager.score));
                    db.setScore(manager.score, user.getString("userName", "NotFound"));
                }
            } else if (manager.totalQuestions == manager.currentRound) {
                v.setText(new String[]{"You Are A True Fan!"});
                UnUploadTrivia();
                if (manager.score > highscore) {
                    bestScore.setText(String.valueOf(manager.score));
                    db.setScore(manager.score, user.getString("userName", "NotFound"));
                }
            } else {
                AdjustScreenAccordingToRound();
            }
        }
    }

    public void updateAnswer(int answerNumber) {
        if (manager.questionsArray[num].correctAnswer == answerNumber) {
            manager.score++;
            media = MediaPlayer.create(this, R.raw.duolingocorrect);
            media.start();
        } else {
            media = MediaPlayer.create(this, R.raw.errorsound);
            media.start();
            wrongCounter++;
            if (wrongCounter <= hearts.length) {
                hearts[wrongCounter - 1].setVisibility(View.INVISIBLE);
            }
        }
        manager.currentRound++;
    }

    public void AdjustScreenAccordingToRound() {
        num = rnd.nextInt(38);
        while (manager.hasQuestionBeen(num)) {
            num = rnd.nextInt(38);
        }
        manager.questionsAsked.add(num);
        updateScore();

        helloQuestion.setText(manager.questionsArray[num].question);
        answerArr[0].setText(manager.questionsArray[num].answersArray[0]);
        answerArr[1].setText(manager.questionsArray[num].answersArray[1]);
        answerArr[2].setText(manager.questionsArray[num].answersArray[2]);
        answerArr[3].setText(manager.questionsArray[num].answersArray[3]);
    }

    public void updateScore() {
        currentPoints.setText("נקודות: " + manager.score);
    }

    public void uploadTrivia() {
        btnArrowTrivia.setVisibility(View.INVISIBLE);
        btnStartTrivia.setVisibility(View.INVISIBLE);
        btnLogOut.setVisibility(View.INVISIBLE);

        currentPoints.setVisibility(View.VISIBLE);
        for (Button button : answerArr) button.setVisibility(View.VISIBLE);
        for (ImageView heart : hearts) heart.setVisibility(View.VISIBLE);
        helloQuestion.setTextColor(Color.WHITE);
    }

    public void UnUploadTrivia() {
        btnArrowTrivia.setVisibility(View.VISIBLE);
        btnStartTrivia.setVisibility(View.VISIBLE);
        btnLogOut.setVisibility(View.VISIBLE);

        for (Button button : answerArr) button.setVisibility(View.INVISIBLE);
        helloQuestion.setTextColor(Color.BLACK);
        helloQuestion.setText("nice game!");
        v.setShowText(true);

        manager.questionsAsked.clear();
    }

    public void logOut() {
        firstTimePreference = getSharedPreferences("firstTime", MODE_PRIVATE);
        firstTimePreference.edit().putBoolean("firstTime", true).apply();
        Intent intent = new Intent(FanTrivia.this, MainActivity.class);
        startActivity(intent);
    }
}
