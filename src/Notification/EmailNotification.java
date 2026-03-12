package Notification;

public class EmailNotification extends Notification {

    private String email;


    public boolean send() {
        System.out.println("Sending email notification...");
        return true;
    }
}
