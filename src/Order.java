import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final Client client;
    private final List<OrderItem> items;
    private final DiscountPolicy discountPolicy;

    public Order(Client client, DiscountPolicy discountPolicy) {
        if (client == null) {
            throw new IllegalArgumentException("Cliente deve ser informado.");
        }
        if (discountPolicy == null) {
            throw new IllegalArgumentException("Política de desconto deve ser informada.");
        }
        this.client = client;
        this.discountPolicy = discountPolicy;
        this.items = new ArrayList<>();
    }

    public void addItem(String productName, int quantity, double price) {
        items.add(new OrderItem(productName, quantity, price));
    }

    public String getClientName() {
        return client.getName();
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (OrderItem item : items) {
            subtotal += item.calculateSubtotal();
        }
        return subtotal;
    }

    public double calculateDiscount() {
        return discountPolicy.calculateDiscount(calculateSubtotal());
    }

    public double calculateFinalTotal() {
        return calculateSubtotal() - calculateDiscount();
    }

    public OrderSummary summarize() {
        double subtotal = calculateSubtotal();
        double discount = discountPolicy.calculateDiscount(subtotal);
        return new OrderSummary(subtotal, discount);
    }

    public void sendConfirmationEmail(EmailService emailService) {
        emailService.sendEmail(client.getEmail(), buildConfirmationMessage());
    }

    private String buildConfirmationMessage() {
        return "Pedido recebido! Obrigado pela compra.";
    }
}
