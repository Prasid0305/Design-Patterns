package strategy.concrete;

import strategy.PaymentStrategy;

public class CreditCardStrategy {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}


