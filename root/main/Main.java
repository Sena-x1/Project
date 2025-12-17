package  main;

import Application.Validation.EmailValidator;
import Application.Auth.LoginIdentifier;
import Application.Validation.UsernameValidator;
import Application.UserInfoMock.UserRepository;
import Application.UserInfoMock.InMemoryUserRepository;
import GUI.Login.Login;

import javax.swing.*;

class Main {
    public static void main(String[] args) {
        //Repo
        UserRepository repo = new InMemoryUserRepository();

        //Validators
        EmailValidator emailValidator = new EmailValidator();
        UsernameValidator usernameValidator = new UsernameValidator();

        //Identifier
        LoginIdentifier loginIdentifier = new LoginIdentifier(emailValidator, usernameValidator, repo);

        SwingUtilities.invokeLater(() -> new Login(loginIdentifier));
    }
}