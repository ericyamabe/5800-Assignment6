package iterator.library;

import iterator.library.Message;
import iterator.library.MessageMemento;
import java.util.ArrayList;
import java.util.Iterator;

public class User implements IterableByUser {
    private String username;
    private Message message;
    private MessageMemento memento = new MessageMemento(this.message);
    private ChatHistory chatHistory;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return this.username;
    }

    public void sendMessage() {
        ArrayList<User> recipients = this.message.getRecipients();
        this.memento.setMessage(this.message);

        for (User recipient : recipients) {
            recipient.receiveMessage(this.message);
        }
    }

    public void setMessage(Message message) {
        this.message = message;
    }

    public String getCurrentMessage() {
        return this.message.getMessage();
    }

    public void receiveMessage(Message message) {
        System.out.println(this.username + " received message: " + message.getMessage());
    }

    public void undoLastMessage() {
        this.message = this.memento.getMessage();
    }

    public void setChatHistory(ChatHistory chatHistory) {
        this.chatHistory = chatHistory;
    }

    @Override
    public SearchMessagesByUser iterator(User userToSearchWith) {
        return new SearchMessagesByUser(this.chatHistory, userToSearchWith);
    }
}
