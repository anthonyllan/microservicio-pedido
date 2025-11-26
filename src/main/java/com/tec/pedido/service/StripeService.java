package com.tec.pedido.service;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StripeService {

    @Value("${stripe.api.key}")
    private String stripeSecretKey;

    public StripeService() {
        // La inicialización se hará en @PostConstruct
    }

    @jakarta.annotation.PostConstruct
    public void init() {
        Stripe.apiKey = stripeSecretKey;
    }

    public PaymentIntent createPaymentIntent(Long amount, String currency, String orderId) throws StripeException {
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
            .setAmount(amount) // Amount in cents
            .setCurrency(currency)
            .putMetadata("order_id", orderId)
            .build();

        return PaymentIntent.create(params);
    }
}