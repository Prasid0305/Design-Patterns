package strategy.concrete;

import strategy.PaymentStrategy;

public class NetbankingStrategy  implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Net Banking");
    }
}

