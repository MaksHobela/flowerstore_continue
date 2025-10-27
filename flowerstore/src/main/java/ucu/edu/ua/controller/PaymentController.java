package ucu.edu.ua.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ucu.edu.ua.payment.CreditCardPaymentStrategy;
import ucu.edu.ua.payment.PayPalPaymentStrategy;
import ucu.edu.ua.payment.Payment;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @GetMapping
    public List<String> getPaymentMethods() {
        return List.of("CreditCard", "PayPal");
    }

    @PostMapping("/pay")
    public String processPayment(@RequestParam String method, @RequestParam double amount) {
        Payment payment;
        
        if (method.equalsIgnoreCase("creditcard")) {
            payment = new CreditCardPaymentStrategy();
        } else if (method.equalsIgnoreCase("paypal")) {
            payment = new PayPalPaymentStrategy();
        } else {
            return "Bad method: " + method;
        }
        
        return payment.pay(amount);
    }

    @PostMapping("/creditcard")
    public String payCreditCard(@RequestParam double amount) {
        Payment payment = new CreditCardPaymentStrategy();
        return payment.pay(amount);
    }

    @PostMapping("/paypal")
    public String payPayPal(@RequestParam double amount) {
        Payment payment = new PayPalPaymentStrategy();
        return payment.pay(amount);
    }
}