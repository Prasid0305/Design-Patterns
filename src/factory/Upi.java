package factory;

public class Upi implements Payment{

    @Override
    public void pay(double amt) {
        System.out.println("paid "+amt+"rs using upi");
    }
}
