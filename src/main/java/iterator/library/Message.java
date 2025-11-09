package iterator.library;

import iterator.library.User;
import java.sql.Timestamp;
import java.util.ArrayList;

public class Message {
    protected User sender;
    protected ArrayList<User>recipients = new ArrayList<User>();
    protected String messageContent;
    protected Timestamp timestamp = new Timestamp(System.currentTimeMillis());

    public Message(User sender, String messageContent, ArrayList<User> recipients) {
        this.sender = sender;
        this.messageContent = messageContent;
        this.recipients = recipients;
    }

    public User getSender() {
        return sender;
    }

    public String getMessage() {
        return this.messageContent;
    }

    public Timestamp getTimestamp() {
        return this.timestamp;
    }

    public ArrayList<User> getRecipients() {
        return this.recipients;
    }
}

