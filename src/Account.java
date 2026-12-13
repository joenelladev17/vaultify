import java.io.Serializable;
import java.util.ArrayList;

public class Account implements Serializable {

    private static final long serialVersionUID = 1L;

    String name;
    String accountNumber;
    String password;
    double balance;

    ArrayList<String> transactions = new ArrayList<>();

    public Account(String name, String accountNumber,
                   String password, double balance) {

        this.name = name;
        this.accountNumber = accountNumber;
        this.password = password;
        this.balance = balance;
    }
}
