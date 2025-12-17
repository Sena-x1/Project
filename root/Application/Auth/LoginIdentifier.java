package Application.Auth;

import Application.Validation.EmailValidator;
import Application.Validation.UsernameValidator;
import Application.UserInfoMock.UserRepository;

import java.util.regex.Pattern;

public class LoginIdentifier {
    private EmailValidator emailValidator;
    private UsernameValidator usernameValidator;
    private UserRepository userRepository;



    public LoginIdentifier(EmailValidator emailValidator,
                           UsernameValidator usernameValidator,
                           UserRepository userRepository) {
        this.emailValidator = emailValidator;
        this.usernameValidator = usernameValidator;
        this.userRepository = userRepository;
    }

    /**
     *
     * @param identifier The string to be checked.
     *                   Will check if it's an email, then if that email is valid,
     *                   or if it's a username and if that username is valid.
     * @return an integer responding to a result,
     * 0 = neither username nor email exist / are wrong
     * 1 = valid email
     * 2 = valid username
     */
    public IdentifierType identify(String identifier) {
        if (identifier == null || identifier.isBlank()) {
            return IdentifierType.INVALID;
        }

        if (emailValidator.looksLikeEmail(identifier)
        && userRepository.emailExists(identifier)) {
            return IdentifierType.EMAIL;
        }

        if (usernameValidator.looksLikeUsername(identifier)
        && userRepository.usernameExists(identifier)) {
            return IdentifierType.USERNAME;
        }
        return IdentifierType.INVALID;
    }

    /*
    public static void main(String[] args) {
        LoginIdentifier login = new LoginIdentifier();
        System.out.println(login.emailOrUser("Admin"));
    }*/
}
