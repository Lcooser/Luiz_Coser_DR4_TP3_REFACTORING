public class DiscountPolicy {
    private final double rate;

    public DiscountPolicy(double rate) {
        if (rate < 0 || rate > 1) {
            throw new IllegalArgumentException("A taxa de desconto deve estar entre 0 e 1.");
        }
        this.rate = rate;
    }

    public double calculateDiscount(double amount) {
        return amount * rate;
    }
}
