package com.example.imaginedragonsfanapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

import java.util.Random;

public class DisplayGraphics extends View {
    private Paint mpaint;
    private boolean showText;
    private String[] text;

    public String[] getText() {
        return text;
    }

    public void setText(String[] text) {
        this.text = text;
    }

    public DisplayGraphics(Context context, boolean showText, String[] text) {
        super(context);
        mpaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        mpaint.setColor(Color.parseColor(generateRandomColor()));
        mpaint.setStyle(Paint.Style.FILL);
        mpaint.setTextSize(60);
        this.showText = showText;
        this.text = text;

    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if(showText)
        {
            for(int i =0; i < text.length;i++)
            {
                canvas.drawText(text[i], 300, 1200+ i*100, mpaint);
            }

        }
        invalidate();
    }
    public static String generateRandomColor() {
        Random random = new Random();
        int red = random.nextInt(256);
        int green = random.nextInt(256);
        int blue = random.nextInt(256);

        int color = Color.rgb(red, green, blue);

        //substring because we want just red, green and blue values without the alpha value in the beginning of the String
        String hexColor = "#" + Integer.toHexString(color).substring(2);

        return hexColor;
    }
    public boolean isShowText() {
        return showText;
    }

    public void setShowText(boolean showText) {
        this.showText = showText;
    }

}
