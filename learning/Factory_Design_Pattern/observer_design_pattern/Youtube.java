package observer_design_pattern;

import java.util.ArrayList;
import java.util.List;

// Subject interface
interface Channel {
    void subscribe(Subscriber a);
    void unsubscribe(Subscriber a);
    void notifySubscribers();
}

// Observer interface
interface Subscriber {
    void update(String channelName);
}

// Concrete Subject
class ConcreteChannel implements Channel {
    private List<Subscriber> subscribers = new ArrayList<>();
    private String channelName;

    public ConcreteChannel(String name) {
        this.channelName = name;
    }

    @Override
    public void subscribe(Subscriber a) {
        subscribers.add(a);
        System.out.println("Subscriber added!");
    }

    @Override
    public void unsubscribe(Subscriber a) {
        subscribers.remove(a);
        System.out.println("Subscriber removed!");
    }

    @Override
    public void notifySubscribers() {
        for (Subscriber s : subscribers) {
            s.update(channelName);
        }
    }

    // Example: uploading a video triggers notification
    public void uploadVideo(String title) {
        System.out.println("Channel " + channelName + " uploaded: " + title);
        notifySubscribers();
    }
}

// Concrete Observer
class ConcreteSubscriber implements Subscriber {
    private String name;

    public ConcreteSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String channelName) {
        System.out.println(name + " got notified: New video on " + channelName);
    }
}

// Test Class
public class Youtube {
    public static void main(String[] args) {
        ConcreteChannel channel = new ConcreteChannel("TechWithAI");

        Subscriber s1 = new ConcreteSubscriber("Alice");
        Subscriber s2 = new ConcreteSubscriber("Bob");

        channel.subscribe(s1);
        channel.subscribe(s2);

        channel.uploadVideo("Observer Pattern Tutorial");
    }
}
