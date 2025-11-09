package iterator;

import chat.library.BlockMediator;
import iterator.library.ChatServer;
import iterator.library.User;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChatServerTest {
    @Test
    public void chatServerRegisterUserTest() {
        String username = "username";
        User user = new User(username);
        ChatServer chatServer = new ChatServer();
        assertEquals(true, chatServer.registerUser(user));
    }

    @Test
    public void chatServerRegisterUserFailTest() {
        String username = "username";
        String username2 = "username2";
        User user = new User(username);
        User user2 = new User(username2);
        ChatServer chatServer = new ChatServer();
        assertEquals(true, chatServer.registerUser(user));
        assertEquals(true, chatServer.registerUser(user2));
        assertEquals(false, chatServer.registerUser(user));
    }

    @Test
    public void chatServerUnregisterUserTest() {
        String username = "username";
        User user = new User(username);
        ChatServer chatServer = new ChatServer();
        assertEquals(true, chatServer.registerUser(user));
        assertEquals(true, chatServer.unregisterUser(user));
    }

    @Test
    public void chatServerUnegisterUserFailTest() {
        String username = "username";
        String username2 = "username2";
        User user = new User(username);
        User user2 = new User(username2);
        ChatServer chatServer = new ChatServer();
        assertEquals(true, chatServer.registerUser(user));
        assertEquals(true, chatServer.registerUser(user2));
        assertEquals(true, chatServer.unregisterUser(user));
        assertEquals(false, chatServer.unregisterUser(user));
    }

    @Test
    public void chatSetMessageTest() {
        String senderUsername = "sender";
        String recipientUsername = "recipient";
        String messageContent = "Hello World!";
        User sender = new User(senderUsername);
        User recipient = new User(recipientUsername);
        ArrayList<User> recipients = new ArrayList<User>();
        recipients.add(recipient);
        ChatServer chatServer = new ChatServer();
        chatServer.setMessage(sender, messageContent, recipients);
        assertEquals(messageContent,chatServer.getUserCurrentMessage(sender));
    }

    @Test
    public void chatGetMediatorTest() {
        String username = "username";
        chat.library.User user = new chat.library.User(username);
        chat.library.ChatServer chatServer = new chat.library.ChatServer();
        chatServer.registerUser(user);
        BlockMediator blockMediator = chatServer.getBlockedUserMediator(user);
        assertEquals(user, blockMediator.getUser());
    }
}
