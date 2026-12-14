# Lab 12 — Performance Debugging (Day 24, ~150–240')

```bash
mvn -pl labs/lab12-perf-playground spring-boot:run -Dspring-boot.run.jvmArguments="-Xmx256m -XX:+HeapDumpOnOutOfMemoryError"
```
App có **4 endpoint, 4 loại bug hiệu năng khác nhau**. Coi app là hộp đen: **đo trước, đoán sau, đọc code cuối cùng**.

## Công cụ
- Load: `k6`, `wrk`, `hey` hoặc JMeter (vd `hey -z 30s -c 50 http://localhost:8080/api/price/10`)
- `jcmd <pid> Thread.print`, `/actuator/threaddump`, `/actuator/heapdump` → Eclipse MAT
- JFR: `jcmd <pid> JFR.start duration=60s filename=rec.jfr` → JDK Mission Control
- `/actuator/metrics/http.server.requests`, log SQL (`spring.jpa.show-sql=true` hoặc datasource-proxy)

## Deliverable: `incident-report.md` (dùng [`templates/INCIDENT_REPORT.md`](../../templates/INCIDENT_REPORT.md)), 1 mục cho mỗi bug
- Triệu chứng đo được (p50/p95/p99, throughput, CPU, heap) **trước fix**
- Công cụ & bằng chứng (đoạn thread dump, dominator tree, số query, flame graph)
- Root cause → fix → số đo **sau fix**
- Bài học / cách phát hiện sớm (alert, test, review checklist)

> Không được fix bằng cách "tăng RAM / tăng pool size" trừ khi chứng minh đó là root cause.
