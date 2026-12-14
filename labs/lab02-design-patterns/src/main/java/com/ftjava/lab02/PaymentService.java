package com.ftjava.lab02;

import java.math.BigDecimal;

/** TASK 1 — Strategy: adding "MOMO" or "APPLE_PAY" currently means editing this class. */
public class PaymentService {

    public String pay(String method, BigDecimal amount) {
        switch (method) {
            case "CREDIT_CARD":
                BigDecimal fee = amount.multiply(new BigDecimal("0.03"));
                return "Charged " + amount.add(fee) + " via credit card (fee " + fee + ")";
            case "PAYPAL":
                BigDecimal ppFee = amount.multiply(new BigDecimal("0.04")).add(new BigDecimal("0.30"));
                return "Charged " + amount.add(ppFee) + " via PayPal (fee " + ppFee + ")";
            case "BANK_TRANSFER":
                if (amount.compareTo(new BigDecimal("10")) < 0) {
                    throw new IllegalArgumentException("Bank transfer requires at least 10");
                }
                return "Charged " + amount + " via bank transfer (fee 0)";
            case "COD":
                return "Cash on delivery: " + amount;
            default:
                throw new IllegalArgumentException("Unsupported payment method: " + method);
        }
    }
}
