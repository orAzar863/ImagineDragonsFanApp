package com.example.imaginedragonsfanapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.material.card.MaterialCardView;

public class Philanthropy extends AppCompatActivity implements View.OnClickListener{

    private Button btnReturnPhilanthropy, btnArrowPhilanthropy;
    private MaterialCardView[] cards = new MaterialCardView[10];
    private TextView[] expands = new TextView[10];
    private ImageView[] philanImages = new ImageView[10];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_philanthropy);

        init();
    }

    public void init()
    {
        btnReturnPhilanthropy = findViewById(R.id.btnReturnPhilanthropy);
        btnArrowPhilanthropy = findViewById(R.id.btnArrowPhilanthropy);

        btnReturnPhilanthropy.setOnClickListener(this);
        btnArrowPhilanthropy.setOnClickListener(this);

        int key;
        for(int i = 1; i <= 10; i++)
        {
            key = getResources().getIdentifier("expand" + i,"id",getPackageName());
            expands[i-1] = findViewById(key);
            key = getResources().getIdentifier("card" + i,"id",getPackageName());
            cards[i-1] = findViewById(key);
            cards[i-1].setOnClickListener(this);
            key = getResources().getIdentifier("philanImg" + i,"id",getPackageName());
            philanImages[i-1] = findViewById(key);
            key = getResources().getIdentifier("philan" + i,"drawable",getPackageName());
            philanImages[i-1].setImageResource(key);

            cards[i-1].setSoundEffectsEnabled(false);//no default sound when clicked
        }
        //no sound
        btnArrowPhilanthropy.setSoundEffectsEnabled(false);
        btnReturnPhilanthropy.setSoundEffectsEnabled(false);


    }

    @Override
    public void onClick(View view) {
        Intent intent = null;
        if(view == btnReturnPhilanthropy || view == btnArrowPhilanthropy)
        {
            intent = new Intent(Philanthropy.this,MainActivity.class);
            startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this).toBundle());
            return;
        }
        switch (Integer.parseInt(String.valueOf(view.getTag())))
        {
            case 1:
                if(expands[0].length() < 1)
                    expands[0].setText(getString(R.string.expandable1));
                else
                    expands[0].setText("");
                break;
            case 2:
                if(expands[1].length() < 1)
                    expands[1].setText(getString(R.string.expandable2));
                else
                    expands[1].setText("");
                break;
            case 3:
                if(expands[2].length() < 1)
                    expands[2].setText(getString(R.string.expandable3));
                else
                    expands[2].setText("");
                break;
            case 4:
                if(expands[3].length() < 1)
                    expands[3].setText(getString(R.string.expandable4));
                else
                    expands[3].setText("");
                break;
            case 5:
                if(expands[4].length() < 1)
                    expands[4].setText(getString(R.string.expandable5));
                else
                    expands[4].setText("");
                break;
            case 6:
                if(expands[5].length() < 1)
                    expands[5].setText(getString(R.string.expandable6));
                else
                    expands[5].setText("");
                break;
            case 7:
                if(expands[6].length() < 1)
                    expands[6].setText(getString(R.string.expandable7));
                else
                    expands[6].setText("");
                break;
            case 8:
                if(expands[7].length() < 1)
                    expands[7].setText(getString(R.string.expandable8));
                else
                    expands[7].setText("");
                break;
            case 9:
                if(expands[8].length() < 1)
                    expands[8].setText(getString(R.string.expandable9));
                else
                    expands[8].setText("");
                break;
            case 10:
                if(expands[9].length() < 1)
                    expands[9].setText(getString(R.string.expandable10));
                else
                    expands[9].setText("");
                break;
        }
    }
}