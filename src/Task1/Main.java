package Task1;

public class Main {
    public static void main(String[] args) {
        CreditCard creditCard1 = new CreditCard(111, 100);
        CreditCard creditCard2 = new CreditCard(112, 200);
        CreditCard creditCard3 = new CreditCard(113, 300);

        creditCard1.addSomeCash(20);
        creditCard2.addSomeCash(40);
        creditCard3.getSomeCash(140);

        creditCard1.getCurrentAccount();
        creditCard2.getCurrentAccount();
        creditCard3.getCurrentAccount();
    }
}
