package ucu.edu.ua.payment;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class PaymentStrategyTest {

    @Test
    void testCreditCardPaymentReturnsCorrectMessage() {
        Payment payment = new CreditCardPaymentStrategy();
        String result = payment.pay(150.0);
        
        assertNotNull(result);
        assertTrue(result.contains("150.0"));
        assertTrue(result.contains("Credit Card"));
    }

    @Test
    void testPayPalPaymentReturnsGoodMessage() {
        Payment payment = new PayPalPaymentStrategy();
        String result = payment.pay(50.0);
        
        assertNotNull(result);
        assertTrue(result.contains("50.0"));
        assertTrue(result.contains("PayPal"));
    }

    @Test
    void testPayPalWithDifferentAmounts() {
        Payment payment = new PayPalPaymentStrategy();
        
        String result1 = payment.pay(25.5);
        assertTrue(result1.contains("25.5"));
        
        String result2 = payment.pay(100.0);
        assertTrue(result2.contains("100.0"));
    }
}