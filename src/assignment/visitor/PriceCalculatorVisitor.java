package assignment.visitor;


public class PriceCalculatorVisitor implements Visitor {

    private int totalPrice = 0;

    @Override
    public void visit(Book book) {
        int price = book.getPrice();
        int discount = price * 10 / 100; // 10% discount
        totalPrice += (price - discount);

        System.out.println("Book: " + book.getName() +
                " Price after discount: " + (price - discount));
    }

    @Override
    public void visit(Electronics electronics) {
        int price = electronics.getPrice();
        int tax = price * 18 / 100; // 18% tax
        totalPrice += (price + tax);

        System.out.println("Electronics: " + electronics.getName() +
                " Price after tax: " + (price + tax));
    }

    @Override
    public void visit(Grocery grocery) {
        int price = grocery.getPrice();
        totalPrice += price; // no discount or tax

        System.out.println("Grocery: " + grocery.getName() +
                " Price: " + price);
    }

    public int getTotalPrice() {
        return totalPrice;
    }
}
