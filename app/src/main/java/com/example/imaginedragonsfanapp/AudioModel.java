package com.example.imaginedragonsfanapp;

public class AudioModel {
    private String path;//path to song
    private String title;//title of song
    private int albumImagePath;

    public AudioModel(String path, String title, int albumImagePath) {
        this.path = path;
        this.title = title;
        this.albumImagePath = albumImagePath;
    }

    public int getAlbumImagePath() {
        return albumImagePath;
    }

    public void setAlbumImagePath(int albumImagePath) {
        this.albumImagePath = albumImagePath;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
