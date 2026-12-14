package com.ftjava.perf;

import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.ArrayList;
import java.util.List;

@Entity
class Customer {
    @Id @GeneratedValue Long id;
    String name;
    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    List<Purchase> purchases = new ArrayList<>();
}

@Entity
class Purchase {
    @Id @GeneratedValue Long id;
    @ManyToOne(fetch = FetchType.LAZY) Customer customer;
    long amount;
}

interface CustomerRepository extends JpaRepository<Customer, Long> { }
interface PurchaseRepository extends JpaRepository<Purchase, Long> { }
