package Application.Validation;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class EmailValidator {

    private static final String EMAIL_REGEX =
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$";
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(EMAIL_REGEX, Pattern.CASE_INSENSITIVE);

    public EmailValidator() {}

    public boolean looksLikeEmail(String input) {
        if (input == null || input.isBlank()) {
            return false;
        }

        return EMAIL_PATTERN.matcher(input).matches();
    }
}
