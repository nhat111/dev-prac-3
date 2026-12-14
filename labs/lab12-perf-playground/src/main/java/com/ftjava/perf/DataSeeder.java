package com.ftjava.perf;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
class DataSeeder implements CommandLineRunner {
    private final CustomerRepository customers;
    private final PurchaseRepository purchases;

    DataSeeder(CustomerRepository customers, PurchaseRepository purchases) {
        this.customers = customers;
        this.purchases = purchases;
    }

    @Override
    @Transactional
    public void run(String... args) {
        for (int i = 0; i < 500; i++) {
            Customer c = new Customer();
            c.name = "customer-" + i;
            customers.save(c);
            for (int j = 0; j < 5; j++) {
                Purchase p = new Purchase();
                p.customer = c;
                p.amount = (i * 13L + j * 7L) % 1000;
                purchases.save(p);
            }
        }
    }
}
