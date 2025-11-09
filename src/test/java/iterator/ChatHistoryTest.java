package iterator;

import iterator.library.ChatHistory;
import iterator.library.Message;
import iterator.library.User;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChatHistoryTest {
    @Test
    public void addMessageTest() {
        String username = "testuser";
        String messageContent = "test message";
        String recipientUsername = "testuser2";
        ArrayList<User> recipientUsers = new ArrayList<User>();

        User sender = new User(username);
        User recipient = new User(recipientUsername);
        recipientUsers.add(recipient);
        ChatHistory chatHistory = new ChatHistory();

        Message message = new Message(sender, messageContent, recipientUsers);
        chatHistory.addMessage(message);

        Message lastMessage = chatHistory.getLastMessage();
        assertEquals(lastMessage.getMessage(), messageContent);
    }

    @Test
    public void getUserHistoryTest() {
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
        ArrayList<Message> messageHistory = chatHistory.getMessages();

        for(Message msg : messageHistory) {
            assertEquals(msg.getMessage(), messages.get(messageIndex));
            messageIndex++;
        }
    }
}
