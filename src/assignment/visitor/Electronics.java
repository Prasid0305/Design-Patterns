package assignment.visitor;

public class Electronics implements ItemElement {

    private int price;
    private String name;

    public Electronics(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
