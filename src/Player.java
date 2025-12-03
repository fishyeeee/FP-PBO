import java.util.ArrayList;
import java.util.List;

public class Player {
    private String username;
    private int balance;
    private List<Item> inventory;
    private List<SpinHistory> histories;

    public Player(String username) {
        this.username = username;
        this.balance = 0;
        this.inventory = new ArrayList<>();
        this.histories = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public int getBalance() {
        return balance;
    }

    public void topUp(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean deductBalance(int amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public void addHistory(SpinHistory history) {
        histories.add(history);
    }

    public List<SpinHistory> getHistories() {
        return histories;
    }
}
