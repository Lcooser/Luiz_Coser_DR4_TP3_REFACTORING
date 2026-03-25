public class OrderSummary {
    private final double subtotal;
    private final double discount;

    public OrderSummary(double subtotal, double discount) {
        this.subtotal = subtotal;
        this.discount = discount;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFinalTotal() {
        return subtotal - discount;
    }
}
