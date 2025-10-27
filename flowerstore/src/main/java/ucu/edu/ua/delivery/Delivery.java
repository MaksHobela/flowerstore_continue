package ucu.edu.ua.delivery;

import java.util.List;

import ucu.edu.ua.flowerstore.Item;

public interface Delivery {
    String deliver(List<Item> items);
}