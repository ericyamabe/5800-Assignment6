package iterator.library;

import java.util.ArrayList;
import java.util.Iterator;

public class ChatHistory implements IterableByUser {
    private ArrayList<Message> messages = new ArrayList<Message>();

    public void addMessage(Message message) {
        this.messages.add(message);
    }

    public Message getLastMessage() {
        return this.messages.get(this.messages.size() - 1);
    }

    public ArrayList<Message> getMessages() {
        return this.messages;
    }

    @Override
    public ChatHistoryIterator iterator(User userToSearchWith) {
        return new ChatHistoryIterator(this, userToSearchWith);
    }
}

