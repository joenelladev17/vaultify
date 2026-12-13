import javax.swing.*;
import javax.swing.text.AbstractDocument;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankingActions {

    private final BankingSystem app;

    public BankingActions(BankingSystem app) {
        this.app = app;
    }


    private Account getCurrentAccount() {
        return app.getCurrentAccount();
    }

    private String getTransactionDateTime() {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "MMMM dd, yyyy | hh:mm:ss a"
                );

        return now.format(formatter);
    }

    private String showNumberInputDialog(
            String message,
            String title,
            boolean allowDecimal) {

        JTextField inputField = new JTextField(15);

        ((AbstractDocument) inputField.getDocument())
                .setDocumentFilter(
                        new NumberOnlyFilter(allowDecimal)
                );

        Object[] fields = {
                message,
                inputField
        };

        int result = JOptionPane.showConfirmDialog(
                app,
                fields,
                title,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            return inputField.getText();
        }

        return null;
    }

    private void saveAndUpdate() {

        app.getStorage().saveAccounts(app.getAccounts());
        app.refreshDashboard();
    }

    public void depositMoney() {

        String input = JOptionPane.showInputDialog(
                app,
                "Enter deposit amount: PHP",
                "Deposit Money",
                JOptionPane.PLAIN_MESSAGE
        );

        if (input == null) {
            return;
        }

        try {

            double amount = Double.parseDouble(input);

            if (!Double.isFinite(amount) || amount <= 0) {

                JOptionPane.showMessageDialog(
                        app,
                        "Invalid deposit amount!",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

            } else {

                Account current = getCurrentAccount();

                current.balance += amount;

                current.transactions.add(
                        String.format(
                                "Deposited: PHP %,.2f", amount,
                                "Vaultify",
                                JOptionPane.PLAIN_MESSAGE
                        )
                );

                saveAndUpdate();

                JOptionPane.showMessageDialog(
                        app,
                        "Deposit Successful!",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    app,
                    "Enter a valid number.",
                    "Vaultify",
                    JOptionPane.PLAIN_MESSAGE
            );
        }
    }


    public void withdrawMoney() {

        String input = showNumberInputDialog(
                "Enter withdrawal amount: PHP",
                "Withdraw Money",
                true
        );

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {

            double amount = Double.parseDouble(input);

            Account current = getCurrentAccount();

            if (!Double.isFinite(amount) || amount <= 0) {

                JOptionPane.showMessageDialog(
                        app,
                        "Invalid withdrawal amount!",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

            } else if (amount > current.balance) {

                JOptionPane.showMessageDialog(
                        app,
                        "Insufficient Balance.",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

            } else {

                current.balance -= amount;

                current.transactions.add(
                        "TRANSACTION: WITHDRAWAL\n" +
                                "Account Name: " + current.name + "\n" +
                                "Account Number: " + current.accountNumber + "\n" +
                                String.format("Amount: PHP %,.2f\n", amount) +
                                "Date & Time: " + getTransactionDateTime() + "\n" +
                                "-----------------------------------"
                );

                saveAndUpdate();

                JOptionPane.showMessageDialog(
                        app,
                        "Withdrawal Successful!",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    app,
                    "Enter a valid number.",
                    "Vaultify",
                    JOptionPane.PLAIN_MESSAGE
            );
        }
    }


    public void transferMoney() {

        String recipient = showNumberInputDialog(
                "Enter recipient account number:",
                "Transfer Money",
                false
        );

        if (recipient == null || recipient.trim().isEmpty()) {
            return;
        }

        recipient = recipient.trim();

        Account recipientAccount = null;

        for (Account account : app.getAccounts()) {

            if (account.accountNumber.equals(recipient)) {

                recipientAccount = account;
                break;
            }
        }

        if (recipientAccount == null) {

            JOptionPane.showMessageDialog(
                    app,
                    "Recipient account not found.",
                    "Transfer Money",
                    JOptionPane.PLAIN_MESSAGE
            );

            return;
        }

        Account current = getCurrentAccount();

        if (recipientAccount == current) {

            JOptionPane.showMessageDialog(
                    app,
                    "You cannot transfer money to your own account.",
                    "Vaultify",
                    JOptionPane.PLAIN_MESSAGE
            );

            return;
        }

        // Confirm recipient details before transferring
        int confirmation = JOptionPane.showConfirmDialog(
                app,
                "Recipient Name: " + recipientAccount.name +
                        "\nAccount Number: " + recipientAccount.accountNumber +
                        "\n\nIs this the correct recipient?",
                "Confirm Recipient",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        String input = showNumberInputDialog(
                "Enter transfer amount: PHP",
                "Transfer Money",
                true
        );

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {

            double amount = Double.parseDouble(input);

            if (!Double.isFinite(amount) || amount <= 0) {

                JOptionPane.showMessageDialog(
                        app,
                        "Invalid transfer amount.",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

            } else if (amount > current.balance) {

                JOptionPane.showMessageDialog(
                        app,
                        "Insufficient Balance.",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );

            } else {

                current.balance -= amount;
                recipientAccount.balance += amount;

                // Use the same date and time for both accounts
                String transactionDateTime = getTransactionDateTime();

                // Sender's transaction history
                current.transactions.add(
                        "TRANSACTION: MONEY SENT\n" +
                                "Sender Name: " + current.name + "\n" +
                                "Sender Account Number: " + current.accountNumber + "\n" +
                                "Recipient Name: " + recipientAccount.name + "\n" +
                                "Recipient Account Number: " + recipientAccount.accountNumber + "\n" +
                                String.format("Amount: PHP %,.2f\n", amount) +
                                "Date & Time: " + transactionDateTime + "\n" +
                                "-----------------------------------"
                );

                // Recipient's transaction history
                recipientAccount.transactions.add(
                        "TRANSACTION: MONEY RECEIVED\n" +
                                "Sender Name: " + current.name + "\n" +
                                "Sender Account Number: " + current.accountNumber + "\n" +
                                "Recipient Name: " + recipientAccount.name + "\n" +
                                "Recipient Account Number: " + recipientAccount.accountNumber + "\n" +
                                String.format("Amount: PHP %,.2f\n", amount) +
                                "Date & Time: " + transactionDateTime + "\n" +
                                "-----------------------------------"
                );

                saveAndUpdate();

                JOptionPane.showMessageDialog(
                        app,
                        "Transfer Successful!",
                        "Vaultify",
                        JOptionPane.PLAIN_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    app,
                    "Enter a valid number.",
                    "Vaultify",
                    JOptionPane.PLAIN_MESSAGE
            );
        }
    }

    public void showTransaction() {

        JTextArea historyArea = new JTextArea(18, 45);

        historyArea.setEditable(false);
        historyArea.setBackground(new java.awt.Color(15, 23, 42));
        historyArea.setForeground(java.awt.Color.WHITE);
        historyArea.setFont(
                new java.awt.Font("Consolas", java.awt.Font.PLAIN, 14)
        );

        historyArea.setMargin(
                new java.awt.Insets(10, 12, 10, 12)
        );

        historyArea.setText(
                "                       === TRANSACTION HISTORY ===\n\n"
        );

        Account current = getCurrentAccount();

        if (current.transactions.isEmpty()) {

            historyArea.append("No transactions yet.\n");
        }

        for (int i = current.transactions.size() - 1;
             i >= 0; i--) {

            historyArea.append(
                    current.transactions.get(i) + "\n"
            );
        }

        historyArea.setCaretPosition(0);

        JScrollPane scrollPane = new JScrollPane(historyArea);

        scrollPane.setPreferredSize(
                new java.awt.Dimension(600, 400)
        );

        JOptionPane.showMessageDialog(
                app,
                scrollPane,
                "Transaction History",
                JOptionPane.PLAIN_MESSAGE
        );
    }
}

