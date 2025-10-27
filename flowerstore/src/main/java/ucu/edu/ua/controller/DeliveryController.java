package ucu.edu.ua.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ucu.edu.ua.delivery.DHLDeliveryStrategy;
import ucu.edu.ua.delivery.Delivery;
import ucu.edu.ua.delivery.PostDeliveryStrategy;
import ucu.edu.ua.flowerstore.Item;

@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {

    @GetMapping
    public List<String> getDeliveryMethods() {
        return List.of("DHL", "Post");
    }

    @PostMapping("/deliver")
    public String processDelivery(@RequestParam String method, @RequestParam int itemCount) {
        Delivery delivery;
        
        if (method.equalsIgnoreCase("dhl")) {
            delivery = new DHLDeliveryStrategy();
        } else if (method.equalsIgnoreCase("post")) {
            delivery = new PostDeliveryStrategy();
        } else {
            return "Bad method: " + method;
        }
        
        List<Item> items = createItems(itemCount);
        return delivery.deliver(items);
    }

    @PostMapping("/dhl")
    public String deliverDHL(@RequestParam int itemCount) {
        Delivery delivery = new DHLDeliveryStrategy();
        List<Item> items = createItems(itemCount);
        return delivery.deliver(items);
    }

    @PostMapping("/post")
    public String deliverPost(@RequestParam int itemCount) {
        Delivery delivery = new PostDeliveryStrategy();
        List<Item> items = createItems(itemCount);
        return delivery.deliver(items);
    }

    private List<Item> createItems(int count) {
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            items.add(new Item());
        }
        return items;
    }
}