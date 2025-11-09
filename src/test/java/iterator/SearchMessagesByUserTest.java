package iterator;

import iterator.library.ChatHistory;
import iterator.library.Message;
import iterator.library.SearchMessagesByUser;
import iterator.library.User;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchMessagesByUserTest {
    @Test
    public void searchMessageByUserHasNextTest() {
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

        sender.setChatHistory(chatHistory);
        SearchMessagesByUser messagesByUser = new SearchMessagesByUser(chatHistory, sender);

        assertEquals(messagesByUser.hasNext(), true);
    }

    @Test
    public void searchMessageByUserNextTest() {
        int messageIndex = 0;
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

        sender.setChatHistory(chatHistory);
        SearchMessagesByUser messagesByUser = new SearchMessagesByUser(chatHistory, sender);

        while(messagesByUser.hasNext()) {
            Message tempMessage = messagesByUser.next();
            assertEquals(tempMessage.getMessage(),messages.get(messageIndex));
            messageIndex++;
        }
    }
}
