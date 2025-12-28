package session9;

public class Bancomat {
    public static void main(String[] args) {

        ContBancar contBancar1 = new ContBancar("Marian", 1000);
        contBancar1.depunere(100);
        contBancar1.depunere(-100);
        contBancar1.getDetails();
        contBancar1.retragere(60);
        contBancar1.retragere(-60);
        contBancar1.getDetails();
        contBancar1.getDetails();
    }
}
