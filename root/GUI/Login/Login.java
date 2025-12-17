package GUI.Login;

import Application.Auth.IdentifierType;
import Application.Auth.LoginIdentifier;
import GUI.SignUp.SignUp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Login {
    private LoginIdentifier loginIdentifier;

    private JPasswordField password;
    private JTextField identifier;
    private JLabel lblUsername, lblPassword, signUpLabel;
    private JButton btnLogin;

    public Login(LoginIdentifier loginIdentifier) {
        this.loginIdentifier = loginIdentifier;

        JFrame frame = new JFrame("Login");
            frame.setSize(250, 250);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // FRAME LAYOUT (centers content)
            frame.setLayout(new GridBagLayout());

            // CENTER PANEL (wrapper)
            JPanel centerPanel = new JPanel(new GridBagLayout());

            // LOGIN PANEL (vertical stack)
            JPanel loginPanel = new JPanel();
            loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));

            this.lblUsername = new JLabel("Username or Email:");
            this.identifier = new JTextField(20);

            this.lblPassword = new JLabel("Password:");
            this.password = new JPasswordField(20);

            this.btnLogin = new JButton("Login");

            this.signUpLabel = new JLabel("<html><u>No Account? Sign-Up Here.</u></html>");

            // Alignment inside BoxLayout
            this.lblUsername.setAlignmentX(Component.CENTER_ALIGNMENT);
            this.identifier.setAlignmentX(Component.CENTER_ALIGNMENT);
            this.lblPassword.setAlignmentX(Component.CENTER_ALIGNMENT);
            this.password.setAlignmentX(Component.CENTER_ALIGNMENT);
            this.btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
            this.signUpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


            // Prevent vertical stretching
            this.identifier.setMaximumSize(identifier.getPreferredSize());
            this.password.setMaximumSize(password.getPreferredSize());

            // Add spacing
            loginPanel.add(lblUsername);
            loginPanel.add(Box.createVerticalStrut(5));
            loginPanel.add(identifier);
            loginPanel.add(Box.createVerticalStrut(10));
            loginPanel.add(lblPassword);
            loginPanel.add(Box.createVerticalStrut(5));
            loginPanel.add(password);
            loginPanel.add(Box.createVerticalStrut(10));
            loginPanel.add(btnLogin);
            loginPanel.add(Box.createVerticalStrut(5));
            loginPanel.add(signUpLabel);

            //Set a cursor and mouse listener for the Sign-Up 'link'
            this.signUpLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            this.signUpLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    new SignUp();
                }
            });


            this.btnLogin.addActionListener(e -> {
                String input = identifier.getText().trim();
                IdentifierType type = loginIdentifier.identify(input);

                switch (type) {
                    case EMPTY -> {
                        System.out.println("Nothing was provided in the Username or Email field");
                        JOptionPane.showMessageDialog(frame,
                                "Nothing was provided in the Username or Email field");
                    }

                    case INVALID -> {
                        System.out.println("Input was invalid");
                        JOptionPane.showMessageDialog(frame,
                                "Invalid username or email format");
                    }

                    case EMAIL -> {
                        System.out.println("Valid email detected, sending to authentication");
                    }

                    case USERNAME -> {
                        System.out.println("Valid username detected, sending to authentication");
                    }
                }



            });


        frame.add(centerPanel);
        frame.add(loginPanel);
        frame.setVisible(true);
    }

}