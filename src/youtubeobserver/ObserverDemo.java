package youtubeobserver;

import youtubeobserver.impl.Subscriber;
import youtubeobserver.impl.YouTubeChannel;

public class ObserverDemo {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel("TechWithAsylbek");

        Subscriber s1 = new Subscriber("Dana");
        Subscriber s2 = new Subscriber("Aigerim");
        Subscriber s3 = new Subscriber("Rustam");
        Subscriber s4 = new Subscriber("Diyar");

        channel.addSubscriber(s1);
        channel.addSubscriber(s2);
        channel.addSubscriber(s3);
        channel.addSubscriber(s4);

        channel.uploadVideo("Observer Pattern Explained", "Learn how Observer works in Java!");
        channel.uploadVideo("Strategy vs Observer", "Comparison of two behavioral design patterns.");

        channel.removeSubscriber(s3);
        channel.removeSubscriber(s4);

        channel.uploadVideo("Clean Code Principles", "Write cleaner and better Java code!");
    }
}
