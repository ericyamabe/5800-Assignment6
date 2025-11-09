package chat.library;

import java.util.ArrayList;

public class ChatHistory {
    private ArrayList<Message> messages = new ArrayList<Message>();

    public void addMessage(Message message) {
        this.messages.add(message);
    }

    public Message getLastMessage() {
        return this.messages.get(this.messages.size() - 1);
    }

    public ArrayList<Message> getUserMessages(User user) {
        ArrayList<Message> userHistory = new ArrayList<Message>();

        for (Message message : messages) {
            if (message.getSender().equals(user)) {
                userHistory.add(message);
            }
        }

        return userHistory;
    }
}
