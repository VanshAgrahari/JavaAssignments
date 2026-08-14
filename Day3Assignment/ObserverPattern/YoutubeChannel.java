package com.example.myapplication.Day3Assignment.ObserverPattern;
import java.util.ArrayList;
import java.util.List;

class YouTubeChannel {

    private List<Observer> subscribers =
            new ArrayList<>();

    public void subscribe(Observer observer) {

        subscribers.add(observer);
    }

    public void unsubscribe(Observer observer) {

        subscribers.remove(observer);
    }

    public void uploadVideo(String video) {

        System.out.println(
                "Channel uploaded: " + video
        );

        notifySubscribers(video);
    }

    private void notifySubscribers(String video) {

        for (Observer observer : subscribers) {

            observer.update(video);
        }
    }


}
