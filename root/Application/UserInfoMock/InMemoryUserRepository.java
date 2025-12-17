package Application.UserInfoMock;


import java.util.Set;

public class InMemoryUserRepository implements UserRepository {
    private final Set<String> emails = Set.of(
            "admin@email.com",
            "user1@test.com",
            "user2@test.com"
    );

    private final Set<String> usernames = Set.of(
            "Admin",
            "User1",
            "User2"
    );

    @Override
    public boolean emailExists(String email) {
        return emails.contains(email);
    }

    @Override
    public boolean usernameExists(String username) {
        return usernames.contains(username);
    }
}
