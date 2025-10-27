package ucu.edu.ua.delivery;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import ucu.edu.ua.flowerstore.Item;

class DeliveryStrategyTest {

    @Test
    void testPostDeliveryReturnsCorrectMessage() {
        Delivery delivery = new PostDeliveryStrategy();
        List<Item> items = createItems(7);
        
        String result = delivery.deliver(items);
        
        assertNotNull(result);
        assertTrue(result.contains("7"));
        assertTrue(result.contains("Post"));
    }

    @Test
    void testDHLWithDifferentItemCounts() {
        Delivery delivery = new DHLDeliveryStrategy();
        
        String result1 = delivery.deliver(createItems(1));
        assertTrue(result1.contains("1"));
        
        String result2 = delivery.deliver(createItems(10));
        assertTrue(result2.contains("10"));
    }

    @Test
    void testEmptyDelivery() {
        Delivery dhl = new DHLDeliveryStrategy();
        Delivery post = new PostDeliveryStrategy();
        List<Item> emptyList = new ArrayList<>();
        
        String result1 = dhl.deliver(emptyList);
        String result2 = post.deliver(emptyList);
        
        assertNotNull(result1);
        assertNotNull(result2);
        assertTrue(result1.contains("0"));
        assertTrue(result2.contains("0"));
    }

    @Test
    void testBothStrategiesImplementSameInterface() {
        Delivery delivery1 = new DHLDeliveryStrategy();
        Delivery delivery2 = new PostDeliveryStrategy();
        
        assertTrue(delivery1 instanceof Delivery);
        assertTrue(delivery2 instanceof Delivery);
    }

    @Test
    void testManyItems() {
        Delivery delivery = new DHLDeliveryStrategy();
        List<Item> manyItems = createItems(100);
        
        String result = delivery.deliver(manyItems);
        assertTrue(result.contains("100"));
    }

    private List<Item> createItems(int count) {
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            items.add(new Item());
        }
        return items;
    }
}