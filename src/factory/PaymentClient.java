package factory;

public class PaymentClient {
    public static void main(String[] args) {

        Payment payment1 = PaymentFactory.getPayment("creditcard");
        payment1.pay(1000);

        Payment payment2 = PaymentFactory.getPayment("Upi");
        payment2.pay(500);
    }
}
