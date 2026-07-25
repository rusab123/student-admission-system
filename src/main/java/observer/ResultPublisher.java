package observer;

import java.util.ArrayList;
import java.util.List;

public class ResultPublisher implements Subject {
    private List<Observer> observers;
    private String message;

    public ResultPublisher() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
        System.out.println("✅ " + observer.getObserverName() + " registered for notifications");
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
        System.out.println("❌ " + observer.getObserverName() + " unregistered from notifications");
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void publishResult(String subject, String result) {
        this.message = "📢 Results published for " + subject + ": " + result;
        System.out.println("\n🔔 " + message);
        System.out.println("-------------------------------------------");
        notifyObservers();
        System.out.println("-------------------------------------------\n");
    }

    public List<Observer> getObservers() {
        return observers;
    }
}