package Application.UserInfoMock;

public interface UserRepository {
    boolean emailExists(String email);
    boolean usernameExists(String username);
}
