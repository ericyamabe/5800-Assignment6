package chat;
import chat.library.Message;
import chat.library.MessageMemento;
import chat.library.User;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MessageMementoTest {
    @Test
    public void testMessageMemento() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Hello World!";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);
        Message message = new Message(sender, messageContent,  recipients);
        MessageMemento messageMemento = new MessageMemento(message);
        assertEquals(messageContent, messageMemento.getMessage().getMessage());
    }

    @Test
    public void testSetMessage() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Hello World!";
        String message2Content = "Hola Mundo";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);
        Message message = new Message(sender, messageContent,  recipients);
        Message message2 = new Message(sender, message2Content,  recipients);

        MessageMemento messageMemento = new MessageMemento(message);
        assertEquals(messageContent, messageMemento.getMessage().getMessage());

        messageMemento.setMessage(message2);
        assertEquals(message2Content, messageMemento.getMessage().getMessage());
    }
}
