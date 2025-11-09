package chat;
import chat.library.BlockMediator;
import chat.library.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BlockMediatorTest {
    @Test
    public void testGetUser() {
        String username = "testuser1";
        User user = new User(username);
        BlockMediator blockMediator = new BlockMediator(user);
        assertEquals(blockMediator.getUser().getUsername(), username);
    }

    @Test
    public void testBlockedUser() {
        String username = "testuser1";
        String username2 = "testuser2";
        User user = new User(username);
        User userToBeBlocked = new User(username2);
        BlockMediator blockMediator = new BlockMediator(user);
        blockMediator.blockUser(userToBeBlocked);
        assertEquals(blockMediator.isUserBlocked(userToBeBlocked), true);
    }

    @Test
    public void testUnblockedUser() {
        String username = "testuser1";
        String username2 = "testuser2";
        String username3 = "testuser3";
        User user = new User(username);
        User userToBeBlocked = new User(username2);
        User notBlockedUser = new User(username3);
        BlockMediator blockMediator = new BlockMediator(user);
        blockMediator.blockUser(userToBeBlocked);
        assertEquals(blockMediator.isUserBlocked(notBlockedUser), false);
    }
}
