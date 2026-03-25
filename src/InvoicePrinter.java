public class InvoicePrinter {
    public void print(Order order) {
        OrderSummary summary = order.summarize();
        printClient(order);
        printItems(order);
        printTotals(summary);
    }

    private void printClient(Order order) {
        System.out.println("Cliente: " + order.getClientName());
    }

    private void printItems(Order order) {
        for (OrderItem item : order.getItems()) {
            System.out.println(item.formatForInvoice());
        }
    }

    private void printTotals(OrderSummary summary) {
        System.out.println("Subtotal: R$" + summary.getSubtotal());
        System.out.println("Desconto: R$" + summary.getDiscount());
        System.out.println("Total final: R$" + summary.getFinalTotal());
    }
}
