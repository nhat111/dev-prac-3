package com.ftjava.perf;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * Lab 12: four endpoints, four DIFFERENT performance bugs. Don't read the code first —
 * treat it as a black box, measure, use tools, form hypotheses. Then confirm in code.
 */
@RestController
@RequestMapping("/api")
class PerfController {

    private final CustomerRepository customers;
    private final ExchangeRateClient rates;
    private final ReportService reports;

    PerfController(CustomerRepository customers, ExchangeRateClient rates, ReportService reports) {
        this.customers = customers;
        this.rates = rates;
        this.reports = reports;
    }

    // Symptom: p95 grows with data size, DB CPU high
    @GetMapping("/customers/spending")
    @Transactional(readOnly = true)
    public Map<String, Long> spending() {
        Map<String, Long> result = new LinkedHashMap<>();
        for (Customer c : customers.findAll()) {
            result.put(c.name, c.purchases.stream().mapToLong(p -> p.amount).sum());
        }
        return result;
    }

    // Symptom: fine alone, terrible under concurrency (try 50 concurrent users)
    @GetMapping("/price/{amount}")
    public Map<String, Object> price(@PathVariable long amount, @RequestParam(defaultValue = "USD") String ccy) {
        return Map.of("amount", amount, "ccy", ccy, "converted", amount * rates.rate(ccy));
    }

    // Symptom: heap grows forever, eventually OOM (run with -Xmx256m)
    @GetMapping("/reports/{userId}")
    public Map<String, Object> report(@PathVariable String userId, @RequestParam(defaultValue = "0") long ts) {
        return reports.build(userId, ts);
    }

    // Symptom: CPU 100%, latency grows non-linearly with n
    @GetMapping("/dedupe")
    public Map<String, Object> dedupe(@RequestParam(defaultValue = "20000") int n) {
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String id = "id-" + (i % (n / 2 + 1));
            if (!ids.contains(id)) ids.add(id);
        }
        return Map.of("unique", ids.size());
    }
}
