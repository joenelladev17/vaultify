import java.io.*;
import java.util.ArrayList;

public class AccountStorage {

    private static final String FILE_NAME = "accounts.dat";

    public void saveAccounts(ArrayList<Account> accounts) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            output.writeObject(accounts);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Account> loadAccounts() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            return (ArrayList<Account>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}

