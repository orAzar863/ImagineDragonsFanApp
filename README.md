🎵 Imagine Dragons Fan App

A feature-rich, fan-made Android application celebrating the music, history, and impact of Imagine Dragons.

Welcome to the Imagine Dragons Fan App — a full offline-capable Android experience featuring music playback, trivia, band history, interviews, quotes, philanthropy insights, and more. Built in Android Studio, this app brings fans closer to the band with a smooth, interactive UI.


📥 Installation & Running the Project

Follow these steps to successfully build and run the app in Android Studio:

1️⃣ Clone the Repository
git clone https://github.com/orAzar863/ImagineDragonsFanApp.git

Or download the ZIP from GitHub.

2️⃣ Open the Project in Android Studio

	• Launch Android Studio

	• Select Open

	• Choose the project folder

	• Wait for Gradle to sync

3️⃣ Fix the Missing Constants.java File

After cloning, you will encounter a build error because Constants.java is intentionally ignored by Git (to avoid committing external URLs/sensitive constants).

Create it manually:

Go to:
app/src/main/java/com/example/imaginedragonsfanapp/

Create a file named: Constants.java

Paste this code:

package com.example.imaginedragonsfanapp;

public class Constants {
    // URL for the upcoming shows web page
    public static final String TOUR_URL = "https://www.imaginedragonsmusic.com/tour/#/";
}

Sync Gradle again — the error will disappear.

4️⃣ Build & Run

Connect a device or use an Android emulator

Press Run ▶

Enjoy the app! 🎉


🚀 Features
🎶 Music Player (40+ Tracks)

Play 40+ Imagine Dragons songs directly in the app

Search with keyboard or speech-to-text

Continuous playback

Scrub to any position in a track

Skip forward/back

Persistent notification showing current song

🕹️ Interactive Trivia Quiz

Local device-only sign-in (no Firebase)

Test and improve your Imagine Dragons knowledge

Track your score offline

🕒 Upcoming Shows

Integrated web view displaying official tour updates

Uses the URL from Constants.java

🎤 Band Interviews

Interactive videos with play, pause, and seek

Smooth playback of multiple interviews

🧾 Band History

Learn about the band’s origins, achievements, and evolution

💬 Inspirational Quotes + Widget

Inspirational quotes from Imagine Dragons lyrics

Home screen widget generates new quotes without opening the app

🌍 Philanthropy

Card-based design

Each card opens a dedicated explanation of the band’s contributions to humanitarian and environmental causes

🔗 Good-To-Have Resources

Curated list of useful links

Official social media, news, merch, community pages, and more

🔋🌍 Smart Behavior & Device Awareness
🌍 Country-Based Quiz Access

The trivia quiz uses a geolocation check to determine whether the user’s device is located in an allowed country.
If the region does not match the permitted list, the quiz is disabled.

Uses device location permission

Fully offline (no external APIs required)

🔋 Battery-Aware Music Playback

To preserve battery life, the app automatically prevents music playback when the battery level drops below 20%.

Reduces power usage

Ensures stable device performance

Works without any user configuration


🏗️ Tech Stack

Java + Android Studio

MediaPlayer

RecyclerView / CardView

WebView

Speech-to-Text

Widgets

Local storage (SQLite)

SharedPreferences

Notifications


🎯 Project Goals

Create a polished fan experience

Showcase real-world Android development skills

Include music, widgets, quizzes, video, and web-based features

Serve as a learning resource for other developers


📌 Project Status & Maintenance Notice

This app was originally developed in 2022.
Some external links, tour information, or web-based resources included in the project may have changed since then and could be outdated or unavailable.

The core offline features (music player, quizzes, widget, interviews, quotes, etc.) remain fully functional, but:

External websites may move or update

Older Android versions were originally targeted

Some content may no longer reflect the latest band information

This section provides clarity about the project’s historical context and current reliability.


📄 License

This is a fan-made project and is not affiliated with Imagine Dragons.
All music and media belong to their official owners.

Have Fun!