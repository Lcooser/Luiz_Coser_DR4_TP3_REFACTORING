public class InvoicePrinter {
    public void print(Order order) {
        printClient(order);
        printItems(order);
        printTotals(order);
    }

    private void printClient(Order order) {
        System.out.println("Cliente: " + order.getClientName());
    }

    private void printItems(Order order) {
        for (OrderItem item : order.getItems()) {
            System.out.println(item.formatForInvoice());
        }
    }

    private void printTotals(Order order) {
        System.out.println("Subtotal: R$" + order.calculateSubtotal());
        System.out.println("Desconto: R$" + order.calculateDiscount());
        System.out.println("Total final: R$" + order.calculateFinalTotal());
    }
}
