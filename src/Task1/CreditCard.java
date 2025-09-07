package Task1;

public class CreditCard {
    private final int accountNumber;
    private int currentAmount;

    public CreditCard(int accountNumber, int currentAmount) {
        this.accountNumber = accountNumber;
        this.currentAmount = currentAmount;
    }

    public void setCurrentAmount(int currentAmount) {
        this.currentAmount = currentAmount;
    }

    public void getSomeCash(int amount) {
        if (amount > currentAmount) {
            System.out.println("Недостаточно средст на счету");
        } else {
            currentAmount -= amount;
        }
    }

    public void addSomeCash(int amount) {
        currentAmount += amount;
    }

    public void getCurrentAccount() {
        System.out.println("Остаток на счету: " + currentAmount);
    }
}
