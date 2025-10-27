package ucu.edu.ua.flowerstore;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import ucu.edu.ua.delivery.Delivery;
import ucu.edu.ua.payment.Payment;

@Getter
@Setter
public class Order {
    private List<Item> items = new ArrayList<>();
    private Payment payment;
    private Delivery delivery;

    public void addItem(Item item) {
        items.add(item);
    }

    public double calculateTotalPrice() {
        return items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }

    public String processOrder() {
        double totalPrice = calculateTotalPrice();
        String paymentResult = payment.pay(totalPrice);
        String deliveryResult = delivery.deliver(items);
        
        return paymentResult + ". " + deliveryResult;
    }
}
