package assignment.visitor;
public class Book implements ItemElement {
    private final String name;
    private final int price;
    public Book(String name, int price) {
        this.name = name;
        this.price = price;
    }
    public int getPrice() {
        return price;
    }
    public String getName() {
        return name;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

