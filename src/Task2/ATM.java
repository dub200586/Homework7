package Task2;

public class ATM {
    private int banknote100Number;
    private int banknote50Number;
    private int banknote20Number;

    public ATM(int banknote100Number, int banknote50Number, int banknote20Number) {
        this.banknote100Number = banknote100Number;
        this.banknote50Number = banknote50Number;
        this.banknote20Number = banknote20Number;
    }

    public boolean addBanknotes(int inputBanknote100Number, int inputBanknote50Number, int inputBanknote20Number) {
        if (banknote100Number > 0) {
            banknote100Number += inputBanknote100Number;
        }

        if (banknote50Number > 0) {
            banknote50Number += inputBanknote50Number;
        }

        if (banknote20Number > 0) {
            banknote20Number += inputBanknote20Number;
        }

        return banknote100Number != 0 || banknote50Number != 0 || banknote20Number != 0;
    }

    public boolean getBanknotes(int cash) {
        if (cash > getAmount()) {
            System.out.println("Недостаточно купюр в банкомате");
            return false;
        }

        if (cash % 20 != 0) {
            System.out.println("Минимальная купюра 20. Введите сумму  кратную 20");
            return false;
        }

        int intermediateCash = cash;
        int outBanknote100Number;
        int outBanknote50Number;
        int outBanknote20Number;

        outBanknote100Number = cash / 100;

        if (outBanknote100Number >= banknote100Number) {
            outBanknote100Number = banknote100Number;
            banknote100Number = 0;
            intermediateCash -= outBanknote100Number * 100;
        } else {
            banknote100Number -= outBanknote100Number;
            intermediateCash -= outBanknote100Number * 100;
        }

        outBanknote50Number = intermediateCash / 50;

        if (outBanknote50Number >= banknote50Number) {
            outBanknote50Number = banknote50Number;
            banknote50Number = 0;
            intermediateCash -= outBanknote50Number * 50;
        } else {
            banknote50Number -= outBanknote50Number;
            intermediateCash -= outBanknote50Number * 50;
        }

        outBanknote20Number = intermediateCash / 20;

        if (outBanknote20Number >= banknote20Number) {
            outBanknote20Number = banknote20Number;
            banknote20Number = 0;
        } else {
            banknote20Number -= outBanknote20Number;
        }

        System.out.println("Вывдены купюры: ");
        System.out.println("100: " + outBanknote100Number);
        System.out.println("50: " + outBanknote50Number);
        System.out.println("20: " + outBanknote20Number);

        return true;
    }

    private int getAmount() {
        return banknote100Number * 100 + banknote50Number * 50 + banknote20Number * 20;
    }
}
