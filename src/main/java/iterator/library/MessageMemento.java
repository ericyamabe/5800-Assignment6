package iterator.library;

import iterator.library.Message;
import java.sql.Timestamp;

public class MessageMemento {
    private Message message;
    Timestamp timestamp = new Timestamp(System.currentTimeMillis());

    public MessageMemento(Message message) {
        this.message = message;
    }

    public Message getMessage() {
        return message;
    }

    public void setMessage(Message message) {
        this.message = message;
    }
}

