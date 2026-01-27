package factory;

public class PaymentFactory {
    public static Payment getPayment(String type){
        if(type==null){
            return null;
        } else if (type.equalsIgnoreCase("creditcard")) {
            return new CreditCard();
        }
        else if (type.equalsIgnoreCase("upi")) {
            return new Upi();
        }

        return null;
    }
}




