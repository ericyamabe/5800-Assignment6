package iterator.library;

import iterator.library.BlockMediator;
import iterator.library.ChatHistory;
import iterator.library.Message;
import iterator.library.User;
import java.util.ArrayList;

public class ChatServer {
    private Message message;
    private ArrayList<User> users = new ArrayList<User>();
    private ArrayList<BlockMediator> blockedUsers = new ArrayList<BlockMediator>();
    private ChatHistory chatHistory = new ChatHistory();

    public boolean registerUser(User newUser) {
        int matches = 0;
        for(User user : users) {
            if(user == newUser) {
                matches++;
            }
        }

        if(matches == 0) {
            users.add(newUser);
            this.blockedUsers.add(new BlockMediator(newUser));
            return true;
        }

        return false;
    }

    public boolean unregisterUser(User userToRemove) {
        for (User user : users) {
            if(user == userToRemove) {
                users.remove(user);
                return true;
            }
        }
        return false;
    }

    public void setMessage(User sender, String message, ArrayList<User> recipients) {
        ArrayList<User> copyOfRecipients = new ArrayList<User>();

        for(User recipient : recipients) {
            BlockMediator mediator = this.getBlockedUserMediator(recipient);

            if(!mediator.isUserBlocked(sender)) {
                copyOfRecipients.add(recipient);
            } else if(mediator.isUserBlocked(sender)) {
                System.out.println("Recipient: " + recipient.getUsername() + " has blocked " + sender.getUsername()
                        + " from sending them messages");
            }
        }

        Message newMessage = new Message(sender, message, copyOfRecipients);
        this.chatHistory.addMessage(newMessage);
        sender.setMessage(newMessage);
    }

    public void sendMessage(User sender) {
        sender.sendMessage();
    }

    public void blockUser(User requester, User userToBlock) {
        BlockMediator mediator = this.getBlockedUserMediator(requester);

        if(mediator == null) {
            mediator = new BlockMediator(requester);
        }

        mediator.blockUser(userToBlock);
        this.blockedUsers.add(mediator);
    }

    public void undoLastMessage(User user) {
        user.undoLastMessage();
    }

    public String getUserCurrentMessage(User user) {
        return user.getCurrentMessage();
    }

    public String viewMessageHistory(User user) {
        String response = "\n\nMessage History for: " + user.getUsername();
        Message tempMesssage;
        ChatHistoryIterator userHistory = this.chatHistory.iterator(user);

        while(userHistory.hasNext()) {
            ArrayList<String> recipients = new ArrayList<String>();
            tempMesssage = userHistory.next();
            for(User recipient : tempMesssage.getRecipients()) {
                recipients.add(recipient.getUsername());
            }
            response = response + "\nMessage: " + tempMesssage.getMessage() + ", sent to: " + recipients;
        }
        return response;
    }

    public BlockMediator getBlockedUserMediator(User user) {
        for(BlockMediator mediator : this.blockedUsers) {
            if(mediator.getUser() == user) {
                return mediator;
            }
        }

        BlockMediator mediator = new BlockMediator(user);
        this.blockedUsers.add(mediator);
        return mediator;
    }
}

