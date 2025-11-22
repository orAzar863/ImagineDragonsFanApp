package com.example.imaginedragonsfanapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;

public class UpcomingShows extends AppCompatActivity implements View.OnClickListener {

    private Button btnArrowUpcomingShows;

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upcoming_shows);

        init();

        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebChromeClient(new WebChromeClient());
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        webView.setWebViewClient(new WebViewClient()
        {

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                view.evaluateJavascript("document.getElementById('site-header').style.display='none';" +
                        "document.getElementById('site-footer').style.display='none';"+
                        "document.getElementsByClassName('track-link')[0].style.display='none';", new ValueCallback<String>() {
                    @Override
                    public void onReceiveValue(String s) {
                        Log.e("note", s);
                    }
                });

            }



        });
        webView.loadUrl(Constants.TOUR_URL);
    }


    public void init()
    {
        webView = findViewById(R.id.webView);

        btnArrowUpcomingShows = findViewById(R.id.btnArrowUpcomingShows);

        btnArrowUpcomingShows.setOnClickListener(this);

        //no sound
        btnArrowUpcomingShows.setSoundEffectsEnabled(false);
    }

    @Override
    public void onClick(View view) {
        Intent intent = null;
        if(view == btnArrowUpcomingShows)
        {
            intent = new Intent(UpcomingShows.this,MainActivity.class);
            startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this).toBundle());
        }
    }
    @Override
    public void onBackPressed()
    {
        if(webView.canGoBack())
            webView.goBack();
        else
            finish();
    }
}