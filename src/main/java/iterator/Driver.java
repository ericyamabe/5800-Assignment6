package iterator;

import iterator.library.ChatServer;
import iterator.library.User;

import java.util.ArrayList;

public class Driver {
    public static void main(String[] args) {
        User user1 = new User("user1");
        User user2 = new User("user2");
        User user3 = new User("user3");

        ChatServer chatServer = new ChatServer();
        chatServer.registerUser(user1);
        chatServer.registerUser(user2);
        chatServer.registerUser(user3);

        String message1 = "Hello!";
        String message2 = "Hi there!";
        String message3 = "Welcome!";

        ArrayList<User> userList = new ArrayList<User>();
        userList.add(user3);
        userList.add(user2);

        System.out.println("Sending message: " + message1 + " from " + user1.getUsername());
        chatServer.setMessage(user1, message1, userList);
        chatServer.sendMessage(user1);

        System.out.println("\nSetting message to: " + message2 + " from " + user1.getUsername());
        chatServer.setMessage(user1, message2, userList);

        System.out.println("Undoing last message which is set to: " + chatServer.getUserCurrentMessage(user1));
        chatServer.undoLastMessage(user1);
        chatServer.sendMessage(user1);

        System.out.println("\nBlocking User 1 from User 3");
        chatServer.blockUser(user3, user1);

        System.out.println("\nSetting message to: " + message3 + " from " + user1.getUsername());
        chatServer.setMessage(user1, message3, userList);
        chatServer.sendMessage(user1);

        System.out.println(chatServer.viewMessageHistory(user1));
    }
}

