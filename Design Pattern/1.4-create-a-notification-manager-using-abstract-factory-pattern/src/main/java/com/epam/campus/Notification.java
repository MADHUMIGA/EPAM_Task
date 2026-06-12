package com.epam.campus;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 * Abstract class for Notification Processing
 */
public abstract class Notification {

    private final String from;
    private final String to;
   private final String message;

    public Notification(String from, String to, String message) {
        if(from==null || from.trim().isEmpty()){
            throw new IllegalArgumentException("Sender Mail should not be null");
        }

        if(message==null || message.trim().isEmpty()){
            throw new IllegalArgumentException("Message should not be null");
        }

        if(to==null || to.trim().isEmpty()){
            throw new IllegalArgumentException("Receiver Mail should not be null");
        }
        this.from = from;
        this.to = to;
        this.message = message;
    }

    protected String getMessage() {
        return message;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public abstract void sendNotification();
    public void sentTimestamp(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("Notification sent successfully at "+now.format(formatter));
    }
}
