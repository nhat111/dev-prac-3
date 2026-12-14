package com.ftjava.lab02;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Behaviour that must survive the Strategy refactor. Add a test for your new method (e.g. MOMO). */
class PaymentServiceTest {
    private final PaymentService service = new PaymentService();

    @Test
    void creditCard() {
        assertThat(service.pay("CREDIT_CARD", new BigDecimal("100"))).isEqualTo("Charged 103.00 via credit card (fee 3.00)");
    }

    @Test
    void paypal() {
        assertThat(service.pay("PAYPAL", new BigDecimal("100"))).isEqualTo("Charged 104.30 via PayPal (fee 4.30)");
    }

    @Test
    void bankTransferMinimum() {
        assertThatThrownBy(() -> service.pay("BANK_TRANSFER", new BigDecimal("5"))).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void unsupported() {
        assertThatThrownBy(() -> service.pay("BITCOIN", BigDecimal.ONE)).hasMessageContaining("Unsupported");
    }
}
