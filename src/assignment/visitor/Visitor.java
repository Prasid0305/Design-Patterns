package assignment.visitor;

public interface Visitor {

    void visit(Book book);

    void visit(Electronics electronics);

    void visit(Grocery grocery);
}
