package chat;

import chat.library.Message;
import chat.library.User;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MessageTest {
    @Test
    public void testGetSender() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Hello World!";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);
        Message message = new Message(sender, messageContent,  recipients);
        assertEquals(sender, message.getSender());
    }

    @Test
    public void testGetMessage() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Hello World!";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);
        Message message = new Message(sender, messageContent,  recipients);
        assertEquals(messageContent, message.getMessage());
    }

    @Test
    public void testGetRecipients() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Hello World!";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);
        Message message = new Message(sender, messageContent,  recipients);
        assertEquals(recipients, message.getRecipients());
    }
}
