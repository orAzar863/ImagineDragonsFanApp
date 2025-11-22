package com.example.imaginedragonsfanapp;

import java.util.ArrayList;
import java.util.List;

public class TriviaManager {

    public  int score = 0; //current game score
    public  int currentRound = 0; //current game round (how many questions have been up until now + 1)
    public  TriviaQuestion[] questionsArray; // an array with all the optional questions
    public int totalQuestions = 38;
    public List<Integer> questionsAsked;



    public void initGame() {

        score = 0;
        questionsAsked = new ArrayList<>();
        questionsArray = new TriviaQuestion[totalQuestions];

        for  (int roundNumber = 0; roundNumber < totalQuestions; roundNumber++){
            TriviaQuestion question = new TriviaQuestion();
            question.answersArray  = new String[4];

            switch (roundNumber)
            {
                case 0:

                    question.question=  "In what year did Dan met Andrew Tolman at Brigham University?";
                    question.correctAnswer = 3;
                    question.answersArray[0] = "2000";
                    question.answersArray[1] = "2010";
                    question.answersArray[2] = "2008";
                    question.answersArray[3] = "2014";
                    break;

                case 1:
                    question.question= "The band name derives from?";
                    question.correctAnswer = 4;
                    question.answersArray[0] = "a movie";
                    question.answersArray[1] = "psychological illness";
                    question.answersArray[2] = "non profit organization's name";
                    question.answersArray[3] = "an anagram";
                    break;

                case 2:
                    question.question = "Their first breakthrough was in?";
                    question.correctAnswer = 2;
                    question.answersArray[0] = "California";
                    question.answersArray[1] = "Utah";
                    question.answersArray[2] = "Maryland";
                    question.answersArray[3] = "Nevada";
                    break;

                case 3:
                    question.correctAnswer = 3;
                    question.question = "The first EPs were recorded at";
                    question.answersArray[0] = "Interscope Records";
                    question.answersArray[1] = "WestLake Recording Studios";
                    question.answersArray[2] = "Battle Born Studios";
                    question.answersArray[3] = "Studio X";
                    break;
                case 4:
                    question.correctAnswer = 4;
                    question.question = "The deal with Interscope was _ months after the EP ' It's Time '";
                    question.answersArray[0] = "3";
                    question.answersArray[1] = "1";
                    question.answersArray[2] = "11";
                    question.answersArray[3] = "6";
                    break;
                case 5:
                    question.correctAnswer = 1;
                    question.question = "The Band worked closely with Alex da Kid between ____ and ____";
                    question.answersArray[0] = "2012,2014";
                    question.answersArray[1] = "2014,2016";
                    question.answersArray[2] = "2012,2016";
                    question.answersArray[3] = "2014,2020";
                    break;
                case 6:
                    question.correctAnswer = 2;
                    question.question = "The year Night Vision was released";
                    question.answersArray[0] = "80,000 copies were sold";
                    question.answersArray[1] = "83,000 copies were sold";
                    question.answersArray[2] = "86,000 copies were sold";
                    question.answersArray[3] = "about 100,000 copies were sold";
                    break;
                case 7:
                    question.correctAnswer = 3;
                    question.question = "Radioactive reached number 1 on";
                    question.answersArray[0] = "Billboard Rock Songs";
                    question.answersArray[1] = "Billboard Hot 100";
                    question.answersArray[2] = "Billboard Music Awards";
                    question.answersArray[3] = "Billboard Pop Songs";
                    break;
                case 8:
                    question.correctAnswer = 4;
                    question.question = "Which song entered the top 3 most selling digitally songs ever?";
                    question.answersArray[0] = "Believer";
                    question.answersArray[1] = "Bad Liar";
                    question.answersArray[2] = "On Top Of The World";
                    question.answersArray[3] = "Radioactive";
                    break;
                case 9:
                    question.correctAnswer = 3;
                    question.question = "Night Visions tour took place in";
                    question.answersArray[0] = "North America";
                    question.answersArray[1] = "North and south America";
                    question.answersArray[2] = "Europe and North America";
                    question.answersArray[3] = "Europe and Asia";
                    break;
                case 10:
                    question.correctAnswer = 1;
                    question.question = "In 2013, the most streamed song in Spotify is";
                    question.answersArray[0] = "Radioactive";
                    question.answersArray[1] = "Believer";
                    question.answersArray[2] = "It's Time";
                    question.answersArray[3] = "Natural";
                    break;
                case 11:
                    question.correctAnswer = 1;
                    question.question = "The song ' Warriors ' was released for";
                    question.answersArray[0] = "League Of Legends World Championship";
                    question.answersArray[1] = "Rocket League World Championship";
                    question.answersArray[2] = "Chess World Championship";
                    question.answersArray[3] = "The Olympics";
                    break;
                case 12:
                    question.correctAnswer = 2;
                    question.question = "Second Album = ";
                    question.answersArray[0] = "Evolve";
                    question.answersArray[1] = "Smoke + Mirrors";
                    question.answersArray[2] = "Origins";
                    question.answersArray[3] = "Mercury";
                    break;
                case 13:
                question.correctAnswer = 3;
                question.question = "The Band first No. 1 Album is";
                question.answersArray[0] = "Evolve";
                question.answersArray[1] = "Origins";
                question.answersArray[2] = "Smoke + Mirrors";
                question.answersArray[3] = "Night Visions";
                break;
                case 14:
                    question.correctAnswer = 4;
                    question.question = "The lead single of Smoke + Mirrors is";
                    question.answersArray[0] = "Believer";
                    question.answersArray[1] = "Gold";
                    question.answersArray[2] = "Bad Liar";
                    question.answersArray[3] = "I Bet My Life";
                    break;
                case 15:
                question.correctAnswer = 2;
                question.question = "Smoke + Mirrors tour started in";
                question.answersArray[0] = "Utah";
                question.answersArray[1] = "Oregon";
                question.answersArray[2] = "California";
                question.answersArray[3] = "Paris";
                break;
                case 16:
                question.correctAnswer = 3;
                question.question = "' I Love You All The Time ' released in support of";
                question.answersArray[0] = "Non Profit Organizations";
                question.answersArray[1] = "Tyler's Foundation";
                question.answersArray[2] = "November 2015 Paris Attacks";
                question.answersArray[3] = "Advertising The Band";
                break;
                case 17:
                    question.correctAnswer = 1;
                    question.question = "Smoke + Mirrors ended in";
                    question.answersArray[0] = "Amsterdam";
                    question.answersArray[1] = "Paris";
                    question.answersArray[2] = "London";
                    question.answersArray[3] = "Berlin";
                    break;
                case 18:
                    question.correctAnswer = 2;
                    question.question = "The third album was teased in";
                    question.answersArray[0] = "Facebook";
                    question.answersArray[1] = "Twitter";
                    question.answersArray[2] = "Youtube";
                    question.answersArray[3] = "Instagram";
                    break;
                case 19:
                    question.correctAnswer = 3;
                    question.question = "Evolve's second single is";
                    question.answersArray[0] = "Believer";
                    question.answersArray[1] = "Natural";
                    question.answersArray[2] = "Thunder";
                    question.answersArray[3] = "Shots";
                    break;
                case 20:
                    question.correctAnswer = 2;
                    question.question = "' Whatever It Takes ' is part of";
                    question.answersArray[0] = "Origins";
                    question.answersArray[1] = "Evolve";
                    question.answersArray[2] = "Smoke + Mirrors";
                    question.answersArray[3] = "Mercury";
                    break;
                case 21:
                    question.correctAnswer = 3;
                    question.question = "Evolve tour was held in __ countries";
                    question.answersArray[0] = "13";
                    question.answersArray[1] = "23";
                    question.answersArray[2] = "33";
                    question.answersArray[3] = "43";
                    break;
                case 22:
                    question.correctAnswer = 4;
                    question.question = "Evolve tour was ended in";
                    question.answersArray[0] = "New York";
                    question.answersArray[1] = "Paris";
                    question.answersArray[2] = "Toronto";
                    question.answersArray[3] = "Florida";
                    break;
                case 23:
                    question.correctAnswer = 1;
                    question.question = "Single collaborated with Kygo";
                    question.answersArray[0] = "Born To Be Yours";
                    question.answersArray[1] = "Imagine Dragons";
                    question.answersArray[2] = "Sharks";
                    question.answersArray[3] = "Sucker For Pain";
                    break;
                case 24:
                    question.correctAnswer = 2;
                    question.question = "' Natural ' was released _ days after it was announced on Twitter";
                    question.answersArray[0] = "3";
                    question.answersArray[1] = "5";
                    question.answersArray[2] = "7";
                    question.answersArray[3] = "8";
                    break;
                case 25:
                    question.correctAnswer = 3;
                    question.question = "' Zero ' was used in the end credits of the film";
                    question.answersArray[0] = "Finding Nemo";
                    question.answersArray[1] = "Frozen";
                    question.answersArray[2] = "Ralph Breaks The Internet";
                    question.answersArray[3] = "Moana";
                    break;
                case 26:
                    question.correctAnswer = 1;
                    question.question = "Origin is the _ album";
                    question.answersArray[0] = "4";
                    question.answersArray[1] = "3";
                    question.answersArray[2] = "2";
                    question.answersArray[3] = "1";
                    break;
                case 27:
                    question.correctAnswer = 3;
                    question.question = "Lead single of Origin";
                    question.answersArray[0] = "Zero";
                    question.answersArray[1] = "Natural";
                    question.answersArray[2] = "1 and 2";
                    question.answersArray[3] = "Bad Liar";
                    break;
                case 28:
                    question.correctAnswer = 1;
                    question.question = "' Machine ' is a single in";
                    question.answersArray[0] = "Origins album";
                    question.answersArray[1] = "Evolve album";
                    question.answersArray[2] = "Night Visions album";
                    question.answersArray[3] = "Mercury album";
                    break;
                case 29:
                    question.correctAnswer = 2;
                    question.question = "Italian singer Elisa was featured in";
                    question.answersArray[0] = "Shots";
                    question.answersArray[1] = "Birds";
                    question.answersArray[2] = "Enemy";
                    question.answersArray[3] = "Symphony";
                    break;
                case 30:
                    question.correctAnswer = 4;
                    question.question = "Which album is described as Evolve's sister?";
                    question.answersArray[0] = "Night Visions";
                    question.answersArray[1] = "It doesn't have any";
                    question.answersArray[2] = "Smoke + Mirrors";
                    question.answersArray[3] = "Origins";
                    break;
                case 31:
                    question.correctAnswer = 3;
                    question.question = "This song was recorded for the film Passengrs";
                    question.answersArray[0] = "Believer";
                    question.answersArray[1] = "Zero";
                    question.answersArray[2] = "Levitate";
                    question.answersArray[3] = "Next To Me";
                    break;
                case 32:
                    question.correctAnswer = 1;
                    question.question = "The band self-identified as";
                    question.answersArray[0] = "genreless";
                    question.answersArray[1] = "pop band";
                    question.answersArray[2] = "kpop";
                    question.answersArray[3] = "hard rock";
                    break;
                case 33:
                    question.correctAnswer = 4;
                    question.question = "What can you find in the band's social media?";
                    question.answersArray[0] = "New Single Announcement";
                    question.answersArray[1] = "Upcoming Tour";
                    question.answersArray[2] = "Pictures From The Latest Adventure";
                    question.answersArray[3] = "All Of The Above";
                    break;
                case 34:
                    question.correctAnswer = 2;
                    question.question = "' Wrecked ' is a part of";
                    question.answersArray[0] = "Origins";
                    question.answersArray[1] = "Mercury 1";
                    question.answersArray[2] = "Mercury 2";
                    question.answersArray[3] = "Evolve";
                    break;
                case 35:
                    question.correctAnswer = 1;
                    question.question = "' Demons ' is part of";
                    question.answersArray[0] = "Night Visions";
                    question.answersArray[1] = "Evolve";
                    question.answersArray[2] = "Smoke + Mirrors";
                    question.answersArray[3] = "Mercury 1";
                    break;
                case 36:
                    question.correctAnswer = 2;
                    question.question = "' Enemy ' featured ";
                    question.answersArray[0] = "Elisa";
                    question.answersArray[1] = "JID";
                    question.answersArray[2] = "Alex da Kid";
                    question.answersArray[3] = "Tyler";
                    break;
                case 37:
                    question.correctAnswer = 4;
                    question.question = "Mercury 1 tour started in ___ and ended in ___";
                    question.answersArray[0] = "Utah,California";
                    question.answersArray[1] = "Florida,London";
                    question.answersArray[2] = "Ottawa,Mexico city";
                    question.answersArray[3] = "Florida, California";
                    break;
                case 38:
                    question.correctAnswer = 3;
                    question.question = "Mercury 2 lead single is";
                    question.answersArray[0] = "Enemy";
                    question.answersArray[1] = "Battle Cry";
                    question.answersArray[2] = "Bones";
                    question.answersArray[3] = "I Don't Like Myself";
                    break;

                    //more question about philanthropy

            }
            questionsArray[roundNumber] = question;
        }
    }
    public List<Integer> getQuestionsAsked() {
        return questionsAsked;
    }

    public boolean hasQuestionBeen(int numOfQuestion)
    {
        if(questionsAsked.contains(numOfQuestion))
            return true;
        return false;
    }
}
