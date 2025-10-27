package ucu.edu.ua.delivery;

import java.util.List;

import ucu.edu.ua.flowerstore.Item;

public class DHLDeliveryStrategy implements Delivery {
    
    @Override
    public String deliver(List<Item> items) {
        return "Delivered " + items.size() + " with DHL";
    }
}