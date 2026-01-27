package adapter;
//without paymentProcessor implementation
public class OldPaymentGateway {
    public void payInRupees(int amount) {
        System.out.println("paid " + amount + "rs using OLD gateway");
    }
}
