package com.ftjava.lab01;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Characterization (golden-master) tests: they pin CURRENT behaviour so you can refactor safely.
 * Rule: you may change HOW the processor is constructed/called, but the expected numbers/messages must stay.
 * (XMAS coupon depends on LocalDate.now() — making it testable is part of the exercise.)
 */
class OrderProcessorCharacterizationTest {

    private OrderProcessor processor;

    @BeforeEach
    void setUp() {
        OrderProcessor.stock.put("P001", 100);
        OrderProcessor.stock.put("P002", 5);
        OrderProcessor.stock.put("P003", 0);
        OrderProcessor.sentEmails.clear();
        OrderProcessor.auditLog.clear();
        processor = new OrderProcessor();
    }

    private static List<String[]> items(String[]... rows) {
        return new ArrayList<>(List.of(rows));
    }

    @Test
    void vipSmallOrderInVietnam() {
        String r = processor.process("VIP", "VN", items(new String[]{"P001", "2", "100"}), null, "a@x.com");
        // 200 -10% = 180; ship 0; tax 18 => 198
        assertThat(r).isEqualTo("OK: 198.0");
        assertThat(OrderProcessor.stock.get("P001")).isEqualTo(98);
        assertThat(OrderProcessor.sentEmails).containsExactly("a@x.com|Dear VIP customer, your order total is 198.0. Thank you for being VIP!");
    }

    @Test
    void goldLargeOrderInUsWithSale10() {
        String r = processor.process("GOLD", "US", items(new String[]{"P001", "3", "500"}), "SALE10", "b@x.com");
        // 1500 -10% = 1350; -10 = 1340; ship 20; tax 107.2 => 1467.2
        assertThat(r).isEqualTo("OK: 1467.2");
    }

    @Test
    void normalSmallOrderOtherCountryFreeShip() {
        String r = processor.process("NORMAL", "JP", items(new String[]{"P002", "1", "30"}), "FREESHIP", "c@x.com");
        // 30; ship 0; tax 4.5 => 34.5
        assertThat(r).isEqualTo("OK: 34.5");
    }

    @Test
    void normalSmallOrderVietnamPaysShipping() {
        String r = processor.process("NORMAL", "VN", items(new String[]{"P002", "1", "30"}), null, "c@x.com");
        // 30; ship 5; tax 3 => 38
        assertThat(r).isEqualTo("OK: 38.0");
    }

    @Test
    void unknownCouponIsWarnedButOrderSucceeds() {
        String r = processor.process("NORMAL", "VN", items(new String[]{"P001", "1", "100"}), "HELLO", "d@x.com");
        assertThat(r).isEqualTo("OK: 110.0");
        assertThat(OrderProcessor.auditLog).contains("WARN: unknown coupon HELLO");
    }

    @Test
    void outOfStock() {
        String r = processor.process("NORMAL", "VN", items(new String[]{"P003", "1", "10"}), null, "e@x.com");
        assertThat(r).isEqualTo("ERROR: out of stock P003");
        assertThat(OrderProcessor.sentEmails).isEmpty();
    }

    @Test
    void validationErrors() {
        assertThat(processor.process("", "VN", items(new String[]{"P001", "1", "1"}), null, "a@x.com")).isEqualTo("ERROR: invalid customer");
        assertThat(processor.process("VIP", "VN", items(), null, "a@x.com")).isEqualTo("ERROR: empty order");
        assertThat(processor.process("VIP", "VN", items(new String[]{"P001", "1", "1"}), null, "bad-email")).isEqualTo("ERROR: invalid email");
        assertThat(processor.process("VIP", "VN", items(new String[]{"P999", "1", "1"}), null, "a@x.com")).isEqualTo("ERROR: product not found P999");
        assertThat(processor.process("PLATINUM", "VN", items(new String[]{"P001", "1", "1"}), null, "a@x.com")).isEqualTo("ERROR: invalid customer");
    }

    @Test
    void previewMatchesProcessWhenNoCoupon() {
        double preview = processor.preview("VIP", "VN", items(new String[]{"P001", "2", "100"}));
        assertThat(preview).isEqualTo(198.0);
    }
}
