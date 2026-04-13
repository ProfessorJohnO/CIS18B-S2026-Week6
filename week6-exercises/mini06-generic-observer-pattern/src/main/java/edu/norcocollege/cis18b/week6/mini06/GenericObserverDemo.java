package edu.norcocollege.cis18b.week6.mini06;

public class GenericObserverDemo {

    public static void main(String[] args) {
        Subject<SecurityAlert> stream = new AlertSubject<>();

        stream.subscribe(alert -> System.out.println("Observer A received: " + alert.level()));
        stream.subscribe(alert -> System.out.println("Observer B received: " + alert.level()));

        SecurityAlert alert = new SecurityAlert("HIGH", "login attempts");
        System.out.println("Dispatching alert: " + alert.level() + " " + alert.message());
        stream.notifyObservers(alert);
        // Notifys user that observers are removed and displays alert level
        System.out.println("Observers unsubscribed");
        stream.unsubscribe(alert2 -> System.out.println("Observer A unsubscribed: " + alert.level()));
        stream.unsubscribe(alert2 -> System.out.println("Observer B unsubscribed: " + alert.level()));
        // creates new alert
        // prints out that alerts are being dispatched to observers along with alert level
        // notify all observers
        SecurityAlert alert2 = new SecurityAlert("LOW", "Logout attempts");
        System.out.println("Dispatching alert: " + alert2.level() + " " + alert2.message());
        stream.notifyObservers(alert2);
        

    }
}
