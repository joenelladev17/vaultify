
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private final BankingSystem app;
    private JLabel balanceLabel;
    private JPanel recentList;

    public DashboardPanel(BankingSystem app) {

        this.app = app;

        setLayout(new BorderLayout(0, 20));
        setBackground(BankingSystem.BACKGROUND);

        setBorder(
                BorderFactory.createEmptyBorder(
                        24, 40, 28, 40
                )
        );

        add(buildHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel(
                new BorderLayout(0, 20)
        );

        body.setBackground(BankingSystem.BACKGROUND);

        body.add(
                buildBalanceBanner(),
                BorderLayout.NORTH
        );

        body.add(
                buildActionGrid(),
                BorderLayout.CENTER
        );

        body.add(
                buildRecentActivity(),
                BorderLayout.SOUTH
        );

        add(body, BorderLayout.CENTER);
    }

    private JPanel buildHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(BankingSystem.BACKGROUND);

        JLabel title = new JLabel("VAULTIFY");

        title.setFont(
                new Font(BankingSystem.FONT, Font.BOLD, 28)
        );

        title.setForeground(Color.WHITE);

        JLabel welcome = new JLabel(
                "Welcome back, " +
                        app.getCurrentAccount().name + "!"
        );

        welcome.setFont(
                new Font(BankingSystem.FONT, Font.PLAIN, 15)
        );

        welcome.setForeground(Color.WHITE);

        JButton logoutBtn = new JButton("LOG OUT");

        logoutBtn.setFont(
                new Font(BankingSystem.FONT, Font.BOLD, 14)
        );

        logoutBtn.setForeground(BankingSystem.NAVY);
        logoutBtn.setBackground(Color.WHITE);

        logoutBtn.setOpaque(true);
        logoutBtn.setFocusPainted(false);

        logoutBtn.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        logoutBtn.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BankingSystem.NAVY, 2
                        ),
                        BorderFactory.createEmptyBorder(
                                8, 20, 8, 20
                        )
                )
        );

        logoutBtn.addActionListener(
                e -> app.logout()
        );

        JPanel right = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 18, 0)
        );

        right.setBackground(BankingSystem.BACKGROUND);

        right.add(welcome);
        right.add(logoutBtn);

        header.add(title, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        return header;
    }

    private JPanel buildBalanceBanner() {

        RoundPanel banner = new RoundPanel(
                BankingSystem.NAVY, 18
        );

        banner.setLayout(
                new BoxLayout(banner, BoxLayout.Y_AXIS)
        );

        banner.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 30, 20, 30
                )
        );

        JLabel balanceTitle = new JLabel(
                "AVAILABLE BALANCE"
        );

        balanceTitle.setFont(
                new Font(BankingSystem.FONT, Font.BOLD, 13)
        );

        balanceTitle.setForeground(
                BankingSystem.SECONDARY_TEXT
        );

        balanceTitle.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        balanceLabel = new JLabel();

        balanceLabel.setFont(
                new Font(BankingSystem.FONT, Font.BOLD, 46)
        );

        balanceLabel.setForeground(
                new Color(65, 150, 255)
        );

        balanceLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        banner.add(balanceTitle);
        banner.add(Box.createVerticalStrut(4));
        banner.add(balanceLabel);

        updateBalance();

        return banner;
    }

    private JPanel buildActionGrid() {

        JPanel grid = new JPanel(
                new GridLayout(2, 2, 20, 20)
        );

        grid.setBackground(BankingSystem.BACKGROUND);

        grid.add(
                new ActionCard(
                        "DEPOSIT",
                        "Add money to your account",
                        () -> app.getBankingActions().depositMoney()
                )
        );

        grid.add(
                new ActionCard(
                        "WITHDRAW",
                        "Take cash out of your account",
                        () -> app.getBankingActions().withdrawMoney()
                )
        );

        grid.add(
                new ActionCard(
                        "TRANSFER",
                        "Send money to another account",
                        () -> app.getBankingActions().transferMoney()
                )
        );

        grid.add(
                new ActionCard(
                        "TRANSACTION HISTORY",
                        "See everything that went in and out",
                        () -> app.getBankingActions().showTransaction()
                )
        );

        return grid;
    }

    private JPanel buildRecentActivity() {

        RoundPanel card = new RoundPanel(
                Color.WHITE, 18
        );

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBorder(
                BorderFactory.createEmptyBorder(
                        16, 28, 12, 28
                )
        );

        JLabel title = new JLabel("Recent activity");

        title.setFont(
                new Font(BankingSystem.FONT, Font.BOLD, 16)
        );

        title.setForeground(BankingSystem.NAVY);

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        recentList = new JPanel();

        recentList.setLayout(
                new BoxLayout(recentList, BoxLayout.Y_AXIS)
        );

        recentList.setOpaque(false);

        recentList.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(recentList);

        refreshRecentActivity();

        return card;
    }

    public void refreshRecentActivity() {

        if (recentList == null ||
                app.getCurrentAccount() == null) {
            return;
        }

        recentList.removeAll();

        int size = app.getCurrentAccount().transactions.size();

        if (size == 0) {

            JLabel empty = new JLabel(
                    "No transactions yet. Make a deposit to get started."
            );

            empty.setFont(
                    new Font(BankingSystem.FONT, Font.PLAIN, 14)
            );

            empty.setForeground(BankingSystem.MUTED);

            empty.setBorder(
                    BorderFactory.createEmptyBorder(
                            6, 0, 6, 0
                    )
            );

            empty.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            recentList.add(empty);

        } else {

            for (int i = size - 1;
                 i >= Math.max(0, size - 3); i--) {

                recentList.add(
                        activityRow(
                                app.getCurrentAccount()
                                        .transactions.get(i)
                        )
                );
            }
        }

        recentList.revalidate();
        recentList.repaint();
    }

    private JPanel activityRow(String text) {

        boolean incoming =
                text.startsWith("Deposited") ||
                        text.startsWith("Received");

        JPanel marker = new JPanel();

        marker.setBackground(
                incoming ? BankingSystem.GREEN :
                        BankingSystem.RED
        );

        marker.setPreferredSize(
                new Dimension(4, 18)
        );

        JLabel label = new JLabel(text);

        label.setFont(
                new Font(BankingSystem.FONT, Font.PLAIN, 14)
        );

        label.setForeground(BankingSystem.NAVY);

        JPanel row = new JPanel(
                new BorderLayout(10, 0)
        );

        row.setOpaque(false);

        row.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 0, 5, 0
                )
        );

        row.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        row.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 32)
        );

        row.add(marker, BorderLayout.WEST);
        row.add(label, BorderLayout.CENTER);

        return row;
    }

    public void updateBalance() {

        if (balanceLabel != null &&
                app.getCurrentAccount() != null) {

            balanceLabel.setText(
                    String.format(
                            "PHP %,.2f",
                            app.getCurrentAccount().balance
                    )
            );
        }
    }

    public void refreshData() {

        updateBalance();
        refreshRecentActivity();
    }
}
