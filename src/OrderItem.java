public class OrderItem {
    private final String productName;
    private final int quantity;
    private final double unitPrice;

    public OrderItem(String productName, int quantity, double unitPrice) {
        validateProductName(productName);
        validateQuantity(quantity);
        validateUnitPrice(unitPrice);
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public double calculateSubtotal() {
        return quantity * unitPrice;
    }

    public String formatForInvoice() {
        return quantity + "x " + productName + " - R$" + unitPrice;
    }

    private void validateProductName(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Nome do produto deve ser informado.");
        }
    }

    private void validateQuantity(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
    }

    private void validateUnitPrice(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Preco deve ser maior ou igual a zero.");
        }
    }
}
