package strategy;


import strategy.concrete.CreditCardStrategy;
import strategy.concrete.NetbankingStrategy;
import strategy.concrete.UpiStrategy;
import strategy.context.PaymentContext;

public class StrategyTest {

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        context.setPaymentStrategy((PaymentStrategy) new CreditCardStrategy());
        context.makePayment(1000);

        context.setPaymentStrategy(new UpiStrategy());
        context.makePayment(500);

        context.setPaymentStrategy(new NetbankingStrategy());
        context.makePayment(2000);
    }
}

