package iterator.library;

import java.util.ArrayList;
import java.util.Iterator;

public class ChatHistoryIterator implements Iterator {
    private User userToSearch;
    private int indexInMessagesCollection;
    private ArrayList<Message> messages;

    public ChatHistoryIterator(ChatHistory chatHistory, User userToSearch) {
        this.messages = chatHistory.getMessages();
        this.userToSearch = userToSearch;
    }

    @Override
    public boolean hasNext() {
        while(this.indexInMessagesCollection < this.messages.size()) {
            if(this.messages.get(this.indexInMessagesCollection).getSender() == this.userToSearch) {
                return true;
            } else {
                this.indexInMessagesCollection++;
            }
        }
        return false;
    }

    @Override
    public Message next() {
        if(this.hasNext()){
            return this.messages.get(this.indexInMessagesCollection++);
        }
        return null;
    }
}
