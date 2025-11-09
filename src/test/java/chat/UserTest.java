package chat;

import chat.library.Message;
import chat.library.User;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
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
}
