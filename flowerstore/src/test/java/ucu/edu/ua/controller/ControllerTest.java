package ucu.edu.ua.controller;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ucu.edu.ua.flowerstore.Flower;

class ControllerTest {

    private PaymentController paymentController;
    private DeliveryController deliveryController;
    private FlowerController flowerController;

    @BeforeEach
    void setUp() {
        paymentController = new PaymentController();
        deliveryController = new DeliveryController();
        flowerController = new FlowerController();
    }

    @Test
    void testGetPaymentMethods() {
        var methods = paymentController.getPaymentMethods();
        
        assertNotNull(methods);
        assertEquals(2, methods.size());
        assertTrue(methods.contains("CreditCard"));
        assertTrue(methods.contains("PayPal"));
    }

    @Test
    void testPayWithCreditCard() {
        String result = paymentController.processPayment("creditcard", 100.0);
        
        assertTrue(result.contains("100.0"));
        assertTrue(result.contains("Credit Card"));
    }

    @Test
    void testPayWithPayPal() {
        String result = paymentController.processPayment("paypal", 50.0);
        
        assertTrue(result.contains("50.0"));
        assertTrue(result.contains("PayPal"));
    }

    @Test
    void testCreditCardEndpoint() {
        String result = paymentController.payCreditCard(200.0);
        
        assertTrue(result.contains("200.0"));
        assertTrue(result.contains("Credit Card"));
    }

    @Test
    void testPayPalEndpoint() {
        String result = paymentController.payPayPal(150.0);
        
        assertTrue(result.contains("150.0"));
        assertTrue(result.contains("PayPal"));
    }

    @Test
    void testPaymentCaseInsensitive() {
        String result1 = paymentController.processPayment("CREDITCARD", 100.0);
        assertTrue(result1.contains("Credit Card"));
        
        String result2 = paymentController.processPayment("PayPal", 100.0);
        assertTrue(result2.contains("PayPal"));
    }

    @Test
    void testGetDeliveryMethods() {
        var methods = deliveryController.getDeliveryMethods();
        
        assertNotNull(methods);
        assertEquals(2, methods.size());
        assertTrue(methods.contains("DHL"));
        assertTrue(methods.contains("Post"));
    }

    @Test
    void testDeliverWithDHL() {
        String result = deliveryController.processDelivery("dhl", 5);
        
        assertTrue(result.contains("5"));
        assertTrue(result.contains("DHL"));
    }

    @Test
    void testDeliverWithPost() {
        String result = deliveryController.processDelivery("post", 3);
        
        assertTrue(result.contains("3"));
        assertTrue(result.contains("Post"));
    }

    @Test
    void testDHLEndpoint() {
        String result = deliveryController.deliverDHL(10);
        
        assertTrue(result.contains("10"));
        assertTrue(result.contains("DHL"));
    }

    @Test
    void testPostEndpoint() {
        String result = deliveryController.deliverPost(7);
        
        assertTrue(result.contains("7"));
        assertTrue(result.contains("Post"));
    }

    @Test
    void testDeliveryCaseInsensitive() {
        String result1 = deliveryController.processDelivery("DHL", 5);
        assertTrue(result1.contains("DHL"));
        
        String result2 = deliveryController.processDelivery("POST", 5);
        assertTrue(result2.contains("Post"));
    }

    @Test
    void testZeroItems() {
        String result = deliveryController.deliverDHL(0);
        assertTrue(result.contains("0"));
    }

    @Test
    void testManyItems() {
        String result = deliveryController.deliverPost(100);
        assertTrue(result.contains("100"));
    }

    @Test
    void testGetFlowers() {
        List<Flower> flowers = flowerController.getFlowers();
        
        assertNotNull(flowers);
        assertEquals(3, flowers.size());
    }

    @Test
    void testGetTulips() {
        List<Flower> tulips = flowerController.getTulips();
        
        assertNotNull(tulips);
        assertEquals(2, tulips.size());
        tulips.forEach(flower -> assertEquals("TULIP", flower.getType().toString()));
    }

    @Test
    void testFlowerPrices() {
        List<Flower> flowers = flowerController.getFlowers();
        
        assertTrue(flowers.get(0).getPrice() > 0);
        assertTrue(flowers.get(1).getPrice() > 0);
        assertTrue(flowers.get(2).getPrice() > 0);
    }

    @Test
    void testFlowerColors() {
        List<Flower> flowers = flowerController.getFlowers();
        
        assertNotNull(flowers.get(0).getColor());
        assertNotNull(flowers.get(1).getColor());
        assertNotNull(flowers.get(2).getColor());
    }
}