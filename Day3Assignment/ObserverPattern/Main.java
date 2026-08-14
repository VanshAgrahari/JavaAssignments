package com.example.myapplication.Day3Assignment.ObserverPattern;

public class Main {

    public static void main(String[] args) {

        YouTubeChannel channel =
                new YouTubeChannel();

        Subscriber user1 =
                new Subscriber("Rahul");

        Subscriber user2 =
                new Subscriber("Amit");

        channel.subscribe(user1);

        channel.subscribe(user2);

        channel.uploadVideo(
                "Java Observer Pattern"
        );

        channel.unsubscribe(user1);

        channel.uploadVideo(
                "Java State Pattern"
        );
    }
}
