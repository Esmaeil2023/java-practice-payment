import payments.*;

public class Shop {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        Payment p2 = new PayPalPayment();
        Payment p3 = new BankTransferPayment();

        p1.pay(100.0);
        p2.pay(200.0);
        p3.pay(300.0);
    }
}
