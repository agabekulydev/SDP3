package youtubeobserver.impl;

import youtubeobserver.core.Observer;
import youtubeobserver.core.Subject;
import youtubeobserver.model.Video;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Subject {
    private final String name;
    private final List<Observer> subscribers = new ArrayList<>();
    private final List<Video> videos = new ArrayList<>();

    public YouTubeChannel(String name) {
        this.name = name;
    }

    @Override
    public void addSubscriber(Observer observer) {
        subscribers.add(observer);
        System.out.println(observer + " subscribed to " + name);
    }

    @Override
    public void removeSubscriber(Observer observer) {
        subscribers.remove(observer);
        System.out.println(observer + " unsubscribed from " + name);
    }

    @Override
    public void notifySubscribers(String videoTitle) {
        for (Observer sub : subscribers) {
            sub.update(name, videoTitle);
        }
    }

    public void uploadVideo(String title, String description) {
        Video video = new Video(title, description);
        videos.add(video);
        System.out.println("📢 " + name + " uploaded a new video: " + title);
        notifySubscribers(title);
    }
}
