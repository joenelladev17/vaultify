import javax.swing.*;
import javax.swing.text.AbstractDocument;
import java.util.ArrayList;
import java.util.function.Consumer;

public class AuthActions {

    private final JFrame parent;
    private final ArrayList<Account> accounts;
    private final AccountStorage storage;
    private final Consumer<Account> onLogin;

    public AuthActions(JFrame parent,
                       ArrayList<Account> accounts,
                       AccountStorage storage,
                       Consumer<Account> onLogin) {

        this.parent = parent;
        this.accounts = accounts;
        this.storage = storage;
        this.onLogin = onLogin;
    }

    public void createAccount() {

        JTextField nameField = new JTextField();
        JTextField numberField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        ((AbstractDocument) numberField.getDocument())
                .setDocumentFilter(new NumberOnlyFilter());

        Object[] fields = {
                "Account Holder Name: ", nameField,
                "Account Number: ", numberField,
                "Password: ", passwordField
        };

        int result = JOptionPane.showConfirmDialog(
                parent,
                fields,
                "Create Account",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String name = nameField.getText().trim();
        String number = numberField.getText().trim();
        String password = new String(
                passwordField.getPassword()
        );

        if (name.isEmpty() || number.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    parent,
                    "Please complete all fields.",
                    "Vaultify",
                    JOptionPane.PLAIN_MESSAGE
            );

            return;
        }

        for (Account account : accounts) {

            if (account.accountNumber.equals(number)) {

                JOptionPane.showMessageDialog(
                        parent,
                        "Account number already exists.",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

                return;
            }
        }

        Account newAccount = new Account(
                name,
                number,
                password,
                50.00
        );

        accounts.add(newAccount);

        storage.saveAccounts(accounts);

        JOptionPane.showMessageDialog(
                parent,
                "Account created successfully!\n" +
                        "Initial Balance: PHP 50.00",
                "Vaultify",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    public void login() {

        JTextField numberField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        ((AbstractDocument) numberField.getDocument())
                .setDocumentFilter(new NumberOnlyFilter());

        Object[] fields = {
                "Account Number: ", numberField,
                "Password: ", passwordField
        };

        int result = JOptionPane.showConfirmDialog(
                parent,
                fields,
                "Account Login",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String number = numberField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );

        for (Account account : accounts) {

            if (account.accountNumber.equals(number)
                    && account.password.equals(password)) {

                JOptionPane.showMessageDialog(
                        parent,
                        "Welcome, " + account.name + "!",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

                onLogin.accept(account);

                return;
            }
        }

        JOptionPane.showMessageDialog(
                parent,
                "Incorrect account number or password.",
                "Vaultify",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    public void forgotPassword() {

        JTextField numberField = new JTextField();
        JTextField nameField = new JTextField();
        JPasswordField newPasswordField = new JPasswordField();

        ((AbstractDocument) numberField.getDocument())
                .setDocumentFilter(new NumberOnlyFilter());


        Object[] fields = {
                "Account Number: ", numberField,
                "Account Holder Name: ", nameField,
                "New Password: ", newPasswordField
        };

        int result = JOptionPane.showConfirmDialog(
                parent,
                fields,
                "Recover Account Password",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String number = numberField.getText().trim();
        String name = nameField.getText().trim();

        String newPassword = new String(
                newPasswordField.getPassword()
        );

        if (number.isEmpty() || name.isEmpty()
                || newPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    parent,
                    "Please complete all fields.",
                    "Vaultify",
                    JOptionPane.PLAIN_MESSAGE
            );

            return;
        }

        for (Account account : accounts) {

            if (account.accountNumber.equals(number)
                    && account.name.equalsIgnoreCase(name)) {

                account.password = newPassword;

                storage.saveAccounts(accounts);

                JOptionPane.showMessageDialog(
                        parent,
                        "Password changed successfully!",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                parent,
                "Account details do not match.",
                "Vaultify",
                JOptionPane.PLAIN_MESSAGE
        );
    }
}

