package adapter;

public class PaymentClient {
    public static void main(String[] args) {

        // New - no adapter needed
        PaymentProcessor newPayment = new NewPaymentGateway();
        newPayment.pay(1000.50);

        // Old - adapter needed
        PaymentProcessor oldPayment = new PaymentAdapter(new OldPaymentGateway());
        oldPayment.pay(500.75);
    }
}
