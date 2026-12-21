## aoop-p09-Yatra-X
# 🚄 Yatra-X — Concurrent Railway Ticket Booking Simulator

**Course:** Advanced Object-Oriented Programming (AOOP)  
**Tech Stack:** Java 17+ (Zero External Libraries) + Built-in `HttpServer` Web Portal  
**Repository:** `aoop-p09-Yatra-X`

---

## 🎯 Pain Points Solved
- **Double Bookings & Race Conditions During Tatkal Rush:** Traditional booking flows break under sudden spikes of simultaneous users competing for the same berth. Yatra-X eliminates race conditions using per-coach fair FIFO locks (`ReentrantLock(true)`), 30-second temporary seat holds, and a bounded `ThreadPoolExecutor` verified by a built-in concurrency audit (`0` double bookings).
- **Scattered Group Seating:** Families and groups booking together are often split across unrelated coaches or berths. Yatra-X prioritizes adjacent berth allocation within the same coach for groups of up to 6 passengers.
- **Underutilized Seat Capacity on Multi-Stop Routes:** Locking a berth for an entire train journey wastes capacity when passengers travel only partial routes. Segment-based allocation allows the same berth to be safely reused across non-overlapping station intervals (e.g., `BZA → SC` and `SC → NDLS`).
- **Delayed Queue Updates After Cancellations:** Partial or full cancellations normally require manual reconciliation to move waitlisted passengers forward. Yatra-X triggers instant, automated cascade promotions (`RAC → CNF` and `WL → RAC`) with real-time Observer event logs.
- **Vacant Upper-Class Berths During Charting:** Unsold higher-class seats often go empty while lower classes have waitlists. During chart preparation, Yatra-X automatically upgrades opted-in passengers (`SL → 3A → 2A`) at no extra cost and cascades the newly freed berths.
- **Lack of Transparent Audit & Refund Records:** Booking confirmations and partial cancellations frequently lack itemized breakdowns. Yatra-X automatically generates standardized `.txt` booking and cancellation receipts containing PNR, Cancel ID, cancellation charges, refund amount, and payment method.

---

## 📖 Project Description
**Yatra-X** is a multi-threaded railway reservation simulator built entirely in **core Java 17+** with zero external dependencies. Designed around **SOLID principles** and classic **Gang of Four (GoF) design patterns**, it models the end-to-end lifecycle of a real-world train ticketing platform—from route-segment berth allocation and temporary checkout locks to Tatkal stress testing, chart preparation, and automated E-ticket/refund receipt generation.

The platform ships with a **dual-interface architecture** sharing the same thread-safe backend engine:
- An **ANSI-colored Console Application** for interactive terminal workflows and quick administrative testing.
- A **Live Web Portal** powered by Java's built-in `HttpServer` (`http://localhost:8080`), offering real-time coach seat maps, PNR status tracking, cancellations, and an interactive Tatkal rush concurrency simulator.

---
