package Application.Auth;

public enum IdentifierType {
    INVALID,
    EMAIL,
    EMPTY,
    USERNAME;

    public boolean isValid() {
        return this != INVALID;
    }
}
