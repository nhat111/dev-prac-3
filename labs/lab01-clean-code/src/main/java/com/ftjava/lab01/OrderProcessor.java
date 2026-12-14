package com.ftjava.lab01;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * "Legacy" order processor. It works (tests are green) — but nobody wants to touch it.
 * YOUR JOB (Day 2): refactor it WITHOUT changing observable behaviour.
 */
public class OrderProcessor {

    public static Map<String, Integer> stock = new HashMap<>();
    public static List<String> sentEmails = new ArrayList<>();
    public static List<String> auditLog = new ArrayList<>();

    static {
        stock.put("P001", 100);
        stock.put("P002", 5);
        stock.put("P003", 0);
    }

    // process order. returns result string
    public String process(String customerType, String country, List<String[]> items, String couponCode, String email) {
        double total = 0;
        // validate
        if (customerType == null || customerType.equals("")) {
            auditLog.add("ERROR: invalid customer");
            return "ERROR: invalid customer";
        }
        if (items == null || items.size() == 0) {
            auditLog.add("ERROR: empty order");
            return "ERROR: empty order";
        }
        if (email == null || !email.contains("@")) {
            auditLog.add("ERROR: invalid email");
            return "ERROR: invalid email";
        }
        // check stock & calculate
        for (int i = 0; i < items.size(); i++) {
            String[] it = items.get(i); // [productId, qty, price]
            int q = Integer.parseInt(it[1]);
            double p = Double.parseDouble(it[2]);
            if (stock.get(it[0]) == null) {
                auditLog.add("ERROR: product not found " + it[0]);
                return "ERROR: product not found " + it[0];
            }
            if (stock.get(it[0]) < q) {
                auditLog.add("ERROR: out of stock " + it[0]);
                return "ERROR: out of stock " + it[0];
            }
            total = total + q * p;
        }
        // discount
        if (customerType.equals("VIP")) {
            if (total > 1000) {
                total = total - total * 0.15;
            } else {
                total = total - total * 0.1;
            }
        } else if (customerType.equals("GOLD")) {
            if (total > 1000) {
                total = total - total * 0.1;
            } else {
                total = total - total * 0.05;
            }
        } else if (customerType.equals("NORMAL")) {
            if (total > 1000) {
                total = total - total * 0.02;
            }
        } else {
            auditLog.add("ERROR: invalid customer");
            return "ERROR: invalid customer";
        }
        // coupon
        if (couponCode != null) {
            if (couponCode.equals("SALE10")) {
                total = total - 10;
            } else if (couponCode.equals("XMAS")) {
                if (LocalDate.now().getMonthValue() == 12) {
                    total = total - total * 0.2;
                }
            } else if (couponCode.equals("FREESHIP")) {
                // handled below
            } else {
                auditLog.add("WARN: unknown coupon " + couponCode);
            }
        }
        // shipping
        double ship = 0;
        if (country.equals("VN")) {
            if (total < 50 && !"FREESHIP".equals(couponCode)) ship = 5;
        } else if (country.equals("US")) {
            if (!"FREESHIP".equals(couponCode)) ship = 20;
        } else {
            if (!"FREESHIP".equals(couponCode)) ship = 35;
        }
        // tax
        double tax = 0;
        if (country.equals("VN")) tax = total * 0.1;
        else if (country.equals("US")) tax = total * 0.08;
        else tax = total * 0.15;
        double grand = total + ship + tax;
        if (grand < 0) grand = 0;
        grand = Math.round(grand * 100.0) / 100.0;
        // update stock
        for (int i = 0; i < items.size(); i++) {
            String[] it = items.get(i);
            stock.put(it[0], stock.get(it[0]) - Integer.parseInt(it[1]));
        }
        // send email
        String body = "Dear customer, your order total is " + grand + ". Thank you!";
        if (customerType.equals("VIP")) {
            body = "Dear VIP customer, your order total is " + grand + ". Thank you for being VIP!";
        }
        sentEmails.add(email + "|" + body);
        auditLog.add("OK: " + email + " " + grand);
        return "OK: " + grand;
    }

    // same logic as process but only returns the price, used by the "cart preview" screen
    public double preview(String customerType, String country, List<String[]> items) {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            String[] it = items.get(i);
            total = total + Integer.parseInt(it[1]) * Double.parseDouble(it[2]);
        }
        if (customerType.equals("VIP")) {
            if (total > 1000) total = total - total * 0.15; else total = total - total * 0.1;
        } else if (customerType.equals("GOLD")) {
            if (total > 1000) total = total - total * 0.1; else total = total - total * 0.05;
        } else if (customerType.equals("NORMAL")) {
            if (total > 1000) total = total - total * 0.02;
        }
        double ship = 0;
        if (country.equals("VN")) { if (total < 50) ship = 5; }
        else if (country.equals("US")) ship = 20;
        else ship = 35;
        double tax = country.equals("VN") ? total * 0.1 : country.equals("US") ? total * 0.08 : total * 0.15;
        return Math.round((total + ship + tax) * 100.0) / 100.0;
    }
}
