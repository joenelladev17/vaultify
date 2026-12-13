import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BankingSystem extends JFrame {

    private ArrayList<Account> accounts;
    private Account currentAccount;

    private final AccountStorage storage;
    private final AuthActions authActions;
    private final BankingActions bankingActions;

    private DashboardPanel dashboard;

    static final Color BACKGROUND =
            new Color(0, 15, 46);

    static final Color NAVY =
            new Color(19, 29, 46);

    static final Color BLUE =
            new Color(37, 99, 235);

    static final Color BLUE_HOVER =
            new Color(96, 165, 250);

    static final Color MUTED =
            new Color(138, 147, 166);

    static final Color RED =
            new Color(180, 65, 47);

    static final Color GREEN =
            new Color(31, 122, 77);

    static final Color WHITE = Color.WHITE;

    static final Color SECONDARY_TEXT =
            new Color(156, 163, 175);

    static final String FONT = "Segoe UI";


    public BankingSystem() {

        DialogTheme.install();

        storage = new AccountStorage();

        accounts = storage.loadAccounts();

        authActions = new AuthActions(
                this,
                accounts,
                storage,
                this::openDashboard
        );

        bankingActions = new BankingActions(this);

        setTitle("Vaultify | Banking System");

        setSize(950, 700);

        setMinimumSize(
                new Dimension(800, 600)
        );

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        showWelcomeScreen();

        setVisible(true);
    }

    public void showWelcomeScreen() {

        dashboard = null;

        WelcomePanel welcomePanel =
                new WelcomePanel(authActions);

        setContentPane(welcomePanel);

        revalidate();
        repaint();
    }

    public void openDashboard(Account account) {

        currentAccount = account;

        dashboard = new DashboardPanel(this);

        setContentPane(dashboard);

        revalidate();
        repaint();
    }

    public void logout() {

        int result = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Vaultify",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.YES_OPTION) {

            currentAccount = null;

            showWelcomeScreen();
        }
    }

    public void refreshDashboard() {

        if (dashboard != null) {

            dashboard.refreshData();
        }
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public Account getCurrentAccount() {
        return currentAccount;
    }

    public AccountStorage getStorage() {
        return storage;
    }

    public BankingActions getBankingActions() {
        return bankingActions;
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new BankingSystem();

        });
    }
}
