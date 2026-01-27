package strategy.concrete;

import strategy.PaymentStrategy;

public class UpiStrategy implements PaymentStrategy {
        public void pay(double amount) {
            System.out.println("Paid ₹" + amount + " using UPI");
        }
    }



