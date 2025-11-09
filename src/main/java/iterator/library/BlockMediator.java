package iterator.library;

import iterator.library.User;
import java.util.ArrayList;

public class BlockMediator {
    private User user;
    private ArrayList<User> blockedUsers = new ArrayList<User>();

    public BlockMediator(User user) {
        this.user = user;
    }

    public User getUser() {
        return this.user;
    }

    public void blockUser(User user) {
        this.blockedUsers.add(user);
    }

    public boolean isUserBlocked(User user) {
        return this.blockedUsers.contains(user);
    }
}
