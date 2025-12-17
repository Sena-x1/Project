package Application.Validation;

import java.util.ArrayList;

public class UsernameValidator {

    public UsernameValidator() {}

    public boolean looksLikeUsername(String input) {
        return input != null && !input.isBlank();

    }
}