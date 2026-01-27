package factory;

import java.security.PublicKey;

public class CreditCard implements Payment{

    @Override
    public void pay(double amt) {
        System.out.println("paid "+amt+"rs using credit card");
    }
}
