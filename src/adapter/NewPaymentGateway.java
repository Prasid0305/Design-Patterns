package adapter;

public class NewPaymentGateway implements PaymentProcessor{
    public void pay(double amount){
        System.out.println("paid "+amount+" using new gateway");
    }
}
