package iterator;

import iterator.library.ChatHistory;
import iterator.library.ChatHistoryIterator;
import iterator.library.Message;
import iterator.library.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChatHistoryIteratorTest {
    @Test
    public void chatHistoryIteratorTest() {
        Integer messageIndex = 0;
        String username = "testuser";
        ArrayList<String> messages = new ArrayList<String>();
        messages.add("test message");
        messages.add("test message2");
        String recipientUsername = "testuser2";
        ArrayList<User> recipientUsers = new ArrayList<User>();

        User sender = new User(username);
        User recipient = new User(recipientUsername);
        recipientUsers.add(recipient);
        ChatHistory chatHistory = new ChatHistory();
        Message message = new Message(sender, messages.get(0), recipientUsers);
        Message message2 = new Message(sender, messages.get(1), recipientUsers);
        chatHistory.addMessage(message);
        chatHistory.addMessage(message2);

        ChatHistoryIterator chatHistoryIterator = new ChatHistoryIterator(chatHistory, sender);
        Assertions.assertNotNull(chatHistoryIterator);
    }

    @Test
    public void chatHistoryIteratorHasNextTest() {
        String username = "testuser";
        ArrayList<String> messages = new ArrayList<String>();
        messages.add("test message");
        messages.add("test message2");
        String recipientUsername = "testuser2";
        ArrayList<User> recipientUsers = new ArrayList<User>();

        User sender = new User(username);
        User recipient = new User(recipientUsername);
        recipientUsers.add(recipient);
        ChatHistory chatHistory = new ChatHistory();
        Message message = new Message(sender, messages.get(0), recipientUsers);
        Message message2 = new Message(sender, messages.get(1), recipientUsers);
        chatHistory.addMessage(message);
        chatHistory.addMessage(message2);

        ChatHistoryIterator chatHistoryIterator = new ChatHistoryIterator(chatHistory, sender);
        assertEquals(chatHistoryIterator.hasNext(), true);
    }

    @Test
    public void chatHistoryIteratorNextTest() {
        Integer messageIndex = 0;
        String username = "testuser";
        ArrayList<String> messages = new ArrayList<String>();
        messages.add("test message");
        messages.add("test message2");
        String recipientUsername = "testuser2";
        ArrayList<User> recipientUsers = new ArrayList<User>();

        User sender = new User(username);
        User recipient = new User(recipientUsername);
        recipientUsers.add(recipient);
        ChatHistory chatHistory = new ChatHistory();
        Message message = new Message(sender, messages.get(0), recipientUsers);
        Message message2 = new Message(sender, messages.get(1), recipientUsers);
        chatHistory.addMessage(message);
        chatHistory.addMessage(message2);

        ChatHistoryIterator chatHistoryIterator = new ChatHistoryIterator(chatHistory, sender);
        while(chatHistoryIterator.hasNext()) {
            Message tempMessage = chatHistoryIterator.next();
            assertEquals(tempMessage.getMessage(),messages.get(messageIndex));
            messageIndex++;
        }
    }
}
