package assignment.visitor;

import java.util.ArrayList;
import java.util.List;

public class VisitorClient {

    public static void main(String[] args) {

        List<ItemElement> cart = new ArrayList<>();

        cart.add(new Book("Java Basics", 500));
        cart.add(new Electronics("Headphones", 2000));
        cart.add(new Grocery("Rice", 800));

        PriceCalculatorVisitor priceVisitor = new PriceCalculatorVisitor();

        for (ItemElement item : cart) {
            item.accept(priceVisitor);
        }

        System.out.println("Total Cart Price: " + priceVisitor.getTotalPrice());
    }
}
