import javax.swing.*;
import java.awt.*;

public class WelcomePanel extends JPanel {

    public WelcomePanel(AuthActions auth) {

        setLayout(new GridBagLayout());
        setBackground(BankingSystem.BACKGROUND);

        JPanel content = new JPanel();

        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(BankingSystem.BACKGROUND);

        content.setPreferredSize(new Dimension(450, 680));

        content.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        JLabel logo = new JLabel("", SwingConstants.CENTER);

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        java.net.URL imageURL =
                getClass().getResource("/vaultify-logo.png.png");

        if (imageURL != null) {

            ImageIcon icon = new ImageIcon(imageURL);

            Image image = icon.getImage().getScaledInstance(
                    450, 450, Image.SCALE_SMOOTH
            );

            logo.setIcon(new ImageIcon(image));

        } else {

            System.out.println("Vaultify logo not found!");
        }

        JButton createButton =
                createButton("CREATE ACCOUNT");

        JButton loginButton =
                createButton("LOG IN");

        JButton forgotButton =
                createButton("FORGOT PASSWORD");

        JButton exitButton =
                createButton("EXIT");

        createButton.addActionListener(
                e -> auth.createAccount()
        );

        loginButton.addActionListener(
                e -> auth.login()
        );

        forgotButton.addActionListener(
                e -> auth.forgotPassword()
        );

        exitButton.addActionListener(
                e -> System.exit(0)
        );

        content.add(logo);
        content.add(Box.createVerticalStrut(5));

        content.add(createButton);
        content.add(Box.createVerticalStrut(12));

        content.add(loginButton);
        content.add(Box.createVerticalStrut(12));

        content.add(forgotButton);
        content.add(Box.createVerticalStrut(12));

        content.add(exitButton);

        add(content);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(BankingSystem.BLUE);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        Dimension size = new Dimension(220, 42);

        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setMinimumSize(size);

        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }
}

