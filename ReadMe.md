# Real-Time Fraud Detection & Risk Engine

A progressive, from-scratch fraud detection engine built to explore high-throughput payment risk mechanics—velocity checks, rule scoring, caching, and event-driven audit trails.

## Progress
- [x] **v1 (In-Memory):** Plain Java `HashMap` sliding-window velocity rule, high-amount check, and risk scoring.
- [ ] **v2 (API):** Spring Boot REST endpoint (`POST /api/v1/risk/evaluate`).
- [ ] **v3 (Distributed State):** Redis Sorted Sets (`ZSET`) for shared sliding windows.
- [ ] **v4 (Audit & Resilience):** PostgreSQL audit trail, Kafka event decoupling, and shadow mode.

## Run Locally (v1)
```bash
javac FraudEngine.java
java FraudEngine