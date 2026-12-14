package com.ftjava.perf;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
class ReportService {
    // "cache" so we don't rebuild reports
    private static final Map<String, Map<String, Object>> CACHE = new ConcurrentHashMap<>();

    public Map<String, Object> build(String userId, long ts) {
        return CACHE.computeIfAbsent(userId + ":" + ts, k -> {
            Map<String, Object> r = new HashMap<>();
            r.put("user", userId);
            r.put("payload", new byte[100 * 1024]); // 100KB "rendered report"
            return r;
        });
    }
}
