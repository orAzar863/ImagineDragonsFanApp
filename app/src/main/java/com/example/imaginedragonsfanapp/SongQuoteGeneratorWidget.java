package com.example.imaginedragonsfanapp;

import static android.appwidget.AppWidgetManager.ACTION_APPWIDGET_UPDATE;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RemoteViews;

import java.util.Random;

/**
 * Implementation of App Widget functionality.
 */
public class SongQuoteGeneratorWidget extends AppWidgetProvider {


    private static final String ACTION_SONG_UPDATE = "update song";

    static void updateAppWidget(Context context, AppWidgetManager appWidgetManager,
                                int appWidgetId) {

        // Construct the RemoteViews object
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.song_quote_generator_widget);

        // Set the text of the widget
        String newText = "My new text";
        views.setTextViewText(R.id.songNameWidget, "Enter the song's list to enable this feature!");
        views.setTextViewText(R.id.quoteNameWidget, "Enter the song's list to enable this feature!");

        Intent intent = new Intent(context, SongQuoteGeneratorWidget.class);
        intent.setAction(ACTION_SONG_UPDATE);
        intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, new int[] { appWidgetId });
        PendingIntent pendingIntent = PendingIntent.getBroadcast(context, 0, intent, PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.songNameWidget, pendingIntent);

        // Instruct the widget manager to update the widget
        appWidgetManager.updateAppWidget(appWidgetId, views);
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        // There may be multiple widgets active, so update all of them
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }

    @Override
    public void onEnabled(Context context) {
        // Enter relevant functionality for when the first widget is created

    }

    @Override
    public void onDisabled(Context context) {
        // Enter relevant functionality for when the last widget is disabled
    }
    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();
        Random rnd = new Random();
        int songIx = 0;
        int quoteIx = 0;


            if (action.equals(ACTION_SONG_UPDATE)) {
                // Update the widget text here
                if(PlayMusic.getSongs() != null && MainActivity.manager != null) //if the array was initialized in the application - intializes on PlayMusic
                {//and if the quoteArrays was initialized in MainActivity
                songIx = rnd.nextInt(PlayMusic.getSongs().size());
                RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.song_quote_generator_widget);
                views.setTextViewText(R.id.songNameWidget, PlayMusic.getSongs().get(songIx).getTitle());
                quoteIx = rnd.nextInt(MainActivity.manager.quoteArray.length);
                views.setTextViewText(R.id.quoteNameWidget, MainActivity.manager.quoteArray[quoteIx].content);

                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, SongQuoteGeneratorWidget.class), views);
                }
        }

        }
}