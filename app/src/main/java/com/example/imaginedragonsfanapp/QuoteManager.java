package com.example.imaginedragonsfanapp;

public class QuoteManager {
    Quote[] quoteArray;//array of all quotes

    public Quote[] getQuoteArray() {
        return quoteArray;
    }

    public void initQuote()
    {
        quoteArray = new Quote[29];

        for(int i = 0; i < quoteArray.length; i++)
        {
            Quote quote = new Quote();

            switch (i)
            {
                case 0:

                    quote.content =  "Second things second\n" +
                            "Don't you tell me what you think that I could be";
                    quote.corelation = "Believer";
                    break;

                case 1:
                    quote.content = "Don't wanna let you down, but I am hell-bound\n" +
                            "Though this is all for you, don't wanna hide the truth";
                    quote.corelation = "Demons";
                    break;

                case 2:
                    quote.content = "They say it's what you make, I say it's up to fate";
                    quote.corelation ="Demons";
                    break;
                case 3:
                    quote.content = "All systems go, the sun hasn't died\n" +
                            "Deep in my bones, straight from inside";
                    quote.corelation = "Radioactive";
                    break;
                case 4:
                    quote.content = "I wish I could escape it, I don't wanna fake it\n" +
                            "Wish I could erase it, make your heart believe";
                    quote.corelation = "Bad Liar";
                    break;
                case 5:
                    quote.content = "I wage my war, on the world inside\n" +
                            "I take my gun to the enemy's side\n" +
                            "Oh, I've been askin’ for problems, problems, problems";
                    quote.corelation = "Bad Liar";
                    break;
                case 6:
                    quote.content = "I was dreaming of bigger things\n" +
                            "And wanna leave my own life behind";
                    quote.corelation = "Thunder";
                    break;
                case 7:
                    quote.content = "Kids were laughing in my classes\n" +
                            "While I was scheming for the masses\n" +
                            "Who do you think you are?\n" +
                            "Dreaming 'bout being a big star";
                    quote.corelation = "Thunder";
                    break;
                case 8:
                    quote.content =  "Everybody waiting for the fall of man\n" +
                            "Everybody praying for the end of times\n" +
                            "Everybody hoping they could be the one\n" +
                            "I was born to run, I was born for this";
                    quote.corelation = "Whatever It Takes";
                    break;
                case 9:
                    quote.content = "Whatever it takes\n" +
                            "'Cause I love the adrenaline in my veins\n" +
                            "I do whatever it takes\n" +
                            "'Cause I love how it feels when I break the chains";
                    quote.corelation = "Whatever It Takes";
                    break;
                case 10:
                    quote.content = "Whatever it takes\n" +
                            "Yeah, take me to the top\n" +
                            "I'm ready for whatever it takes";
                    quote.corelation = "Whatever It Takes";
                    break;
                case 11:
                    quote.content = "Working hard on something that I'm proud of, out of the box";
                    quote.corelation = "Whatever It Takes";
                    break;
                case 12:
                    quote.content =  "Will you hold the line\n" +
                            "When every one of them has given up and given in?";
                    quote.corelation = "Natural";
                    break;
                case 13:
                    quote.content = "Nothing ever comes without a consequence or cost, tell me\n" +
                            "Will the stars align?";
                    quote.corelation = "Natural";
                    break;
                case 14:
                    quote.content =  "That's the price you pay\n" +
                            "Leave behind your heart and cast away";
                    quote.corelation = "Natural";
                    break;
                case 15:
                    quote.content = "You gotta be so cold\n" +
                            "To make it in this world";
                    quote.corelation =  "Natural";
                    break;
                case 16:
                    quote.content =  "I can taste it, the end is upon us, I swear\n" +
                            "I'm gonna make it\n" +
                            "I'm gonna make it";
                    quote.corelation = "Natural";
                    break;
                case 17:
                    quote.content =  "And the laughter in thе halls and the names that I've been called\n" +
                            "I stack it in my mind, and I'm waitin' for the time\n" +
                            "When I show you what it's like to be words spit in a mic";
                    quote.corelation = "Enemy";
                    break;
                case 18:
                    quote.content =  "And now it's time to build from the bottom of the pit\n" +
                            "Right to the top";
                    quote.corelation = "It's Time";
                    break;
                case 19:
                    quote.content = "I'm just the same as I was\n" +
                            "Now don't you understand?\n" +
                            "That I'm never changing who I am";
                    quote.corelation = "It's Time";
                    break;
                case 20:
                    quote.content = "Let me tell you 'bout it, well let me tell you 'bout it\n" +
                            "They say the truth will set you free\n";
                    quote.corelation = "Zero";
                    break;
                case 21:
                    quote.content = "Find a balance in the middle of the chaos";
                    quote.corelation = "Zero";
                    break;
                case 22:
                    quote.content = "If you love somebody\n" +
                            "Better tell them while they're here";
                    quote.corelation = "On Top Of The World";
                    break;
                case 23:
                    quote.content = "And I know it's hard when you're falling down\n" +
                            "And it's a long way up when you hit the ground, but\n" +
                            "Get up, now, get up, get up, now";
                    quote.corelation = "On Top Of The World";
                    break;
                case 24:
                    quote.content = "Oh, I'm wishin' you're here\n" +
                            "But I'm wishin' you're gone";
                    quote.corelation = "Shots";
                    break;
                case 25:
                    quote.content = "I know I took the path\n" +
                            "That you would never want for me\n" +
                            "I know I let you down, didn't I?";
                    quote.corelation = "I Bet My Life";
                    break;
                case 26:
                    quote.content = "I've told a million lies\n" +
                            "But now I tell a single truth\n" +
                            "There's you in everything I do";
                    quote.corelation = "I Bet My Life";
                    break;
                case 27:
                    quote.content = "Wait until the reaper takes my life\n" +
                            "Never gonna get me out alive\n" +
                            "I will live a thousand million lives";
                    quote.corelation = "Bones";
                    break;
                case 28:
                    quote.content = "There was nevеr gray in black and white\n" +
                            "There was never wrong 'til there was right";
                    quote.corelation = "Bones";
                    break;
                case 29:
                    quote.content = "Drown out the voices in the air\n" +
                            "Leavin' the ones that never cared\n" +
                            "Pickin' the pieces up and buildin' to the sky";
                    quote.corelation = "Bones";
                    break;

            }
            quoteArray[i] = quote;//ordering the quotes in an array, no need of id for the quote
    }
}
}
