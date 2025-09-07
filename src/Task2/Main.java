package Task2;

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM(1, 2, 5);
        atm.addBanknotes(1,2,3);
        atm.getBanknotes(560);
    }
}
