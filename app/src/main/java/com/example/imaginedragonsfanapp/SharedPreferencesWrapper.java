package com.example.imaginedragonsfanapp;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.Objects;

public class SharedPreferencesWrapper {
    private final Context context;
    private final Preference preference;


    public enum Preference {
        MUSICPLAYER("MUSICPLAYER");

        public final String tag;

        Preference(String tag) {
            this.tag = tag;
        }
    }

    public static SharedPreferencesWrapper make(Context context, Preference preference) {
        return new SharedPreferencesWrapper(context, preference);
    }

    private SharedPreferencesWrapper(Context context, Preference preference) {
        this.context = context;
        this.preference = preference;
    }

    private SharedPreferences getSharedPreference() {
        return context.getSharedPreferences(preference.tag, Context.MODE_PRIVATE);
    }

    public boolean clear() {
        return getSharedPreference().edit().clear().commit();
    }
    public String getString(String key, String defValue) {
        return Objects.requireNonNull(getSharedPreference()).getString(key, defValue);
    }

    public void putString(String key, String value) {
        Objects.requireNonNull(getSharedPreference()).edit().putString(key, value).apply();
    }
}
