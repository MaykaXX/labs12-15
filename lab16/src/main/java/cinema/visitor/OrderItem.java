package cinema.visitor;

public interface OrderItem {
    void accept(OrderVisitor visitor);
    String getName();
    double getPrice();
}
