package iterator.library;

import java.util.Iterator;

public class SearchMessagesByUser implements Iterator {
    private ChatHistoryIterator chatHistoryIterator;

    public SearchMessagesByUser(ChatHistory chatHistory, User userToSearchWith) {
        this.chatHistoryIterator = new ChatHistoryIterator(chatHistory, userToSearchWith);
    }

    public boolean hasNext() {
        return chatHistoryIterator.hasNext();
    }

    public Message next() {
        return chatHistoryIterator.next();
    }
}
