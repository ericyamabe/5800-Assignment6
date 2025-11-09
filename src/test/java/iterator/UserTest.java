package iterator;

import iterator.library.ChatHistory;
import iterator.library.Message;
import iterator.library.SearchMessagesByUser;
import iterator.library.User;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {
    @Test
    public void userTest() {
        String username = "user";
        User user = new User(username);
        assertEquals(username, user.getUsername());
    }

    @Test
    public void setAndGetMessageTest() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Hello World!";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);
        Message message = new Message(sender, messageContent, recipients);
        sender.setMessage(message);
        assertEquals(sender.getCurrentMessage(), messageContent);
    }

    @Test
    public void undoLastMessageTest() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Happy Thanksgiving!";
        String messageContent2 = "Happy Halloween!";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);

        Message message = new Message(sender, messageContent, recipients);
        sender.setMessage(message);
        sender.sendMessage();
        assertEquals(sender.getCurrentMessage(), messageContent);

        Message message2 = new Message(sender, messageContent2, recipients);
        sender.setMessage(message2);
        assertEquals(sender.getCurrentMessage(), messageContent2);

        sender.undoLastMessage();
        assertEquals(sender.getCurrentMessage(), messageContent);
    }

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
        SearchMessagesByUser messagesByUser = sender.iterator(sender);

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
        SearchMessagesByUser messagesByUser = sender.iterator(sender);

        while(messagesByUser.hasNext()) {
            Message tempMessage = messagesByUser.next();
            assertEquals(tempMessage.getMessage(),messages.get(messageIndex));
            messageIndex++;
        }
    }
}
