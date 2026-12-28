<div align="center">

# 🚄 Yatra-X

### Concurrent Railway Ticket Booking Simulator

**Book smarter · Allocate efficiently · Handle concurrency safely**

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Dependencies](https://img.shields.io/badge/Dependencies-Zero-16A34A?style=for-the-badge)
![Patterns](https://img.shields.io/badge/GoF_Patterns-6-7C3AED?style=for-the-badge)
![Interfaces](https://img.shields.io/badge/Interfaces-CLI_%26_Web-2563EB?style=for-the-badge)

**Advanced Object-Oriented Programming · KL University, Vijayawada**

[Features](#-core-features) • [Architecture](#-system-architecture) • [Design Patterns](#-design-patterns) • [Progress](#-project-progress) • [Team](#-meet-the-team)

</div>

---

## 📖 Overview

**Yatra-X** is a railway reservation simulator designed in core Java 17+ to model concurrent ticket booking, segment-based berth allocation, Tatkal rush, cancellations, waitlist promotions and chart preparation. Its architecture combines SOLID principles and six GoF design patterns with a shared backend for console and web interfaces.

## ✨ Core Features

| Feature | Problem addressed | Design / Solution |
| :--- | :--- | :--- |
| ⚡ Concurrent booking | Double bookings during Tatkal rush | Fair per-coach locks, 30-second seat holds and bounded worker pool |
| 👥 Smart group seating | Scattered family seating | Adjacent berths prioritized for groups of up to six |
| 🛤️ Segment allocation | Wasted berth capacity | Reuse berths across non-overlapping route segments |
| 🔄 Queue promotions | Delayed cancellation updates | Automatic `RAC → CNF` and `WL → RAC` promotions |
| ⬆️ Auto-upgrades | Vacant higher-class berths | Opt-in `SL → 3A → 2A` upgrades during charting |
| 🧾 Receipts & storage | Missing refund and booking records | Itemized text receipts and file-backed persistence |

> [!NOTE]
> Features describe the intended system capabilities. Implementation progress is tracked below.

## 🏗️ System Architecture

```mermaid
flowchart TD
    CLI[Console Application] --> RS[ReservationSystem]
    WEB[Web Portal / HttpServer] --> RS
    RS --> A[SmartGroupAllocator]
    RS --> B[SeatLockManager / TatkalEngine]
    RS --> C[ChartService / PromotionObserver]
    RS --> D[CoachFactory / Ticket Builder]
    RS --> E[Booking / Cancellation Receipts]
    RS --> F[StorageService / FileStorageService]
    classDef entry fill:#1d4ed8,color:#fff,stroke:#1e40af
    classDef core fill:#7c3aed,color:#fff,stroke:#6d28d9
    classDef service fill:#0f766e,color:#fff,stroke:#115e59
    class CLI,WEB entry
    class RS core
    class A,B,C,D,E,F service
```

<details>
<summary><b>📐 UML Class Diagram</b></summary>

<br>

![Yatra-X UML Class Diagram](docs/uml.png)

</details>

[📄 System Architecture Document](docs/yatrax_architecture.pdf)

## 🛠️ Technology Stack

| Layer | Technology |
| :--- | :--- |
| Backend | Java 17+, Java Collections |
| Concurrency | `ReentrantLock(true)`, `ScheduledExecutorService`, `ThreadPoolExecutor` |
| Web server | Built-in Java `HttpServer`, JSON REST API |
| Frontend | HTML5, CSS3, vanilla JavaScript, CSS 3D transforms |
| Console | ANSI-colored interactive CLI |
| Persistence | Local files and `.txt` receipts |

## 🧩 Design Patterns

| Pattern | Implementation | Purpose |
| :--- | :--- | :--- |
| Singleton | `ReservationSystem` | Shared reservation engine |
| Factory Method | `CoachFactory` | Coach creation |
| Builder | `Ticket.Builder` | Structured ticket construction |
| Strategy | `SeatAllocator`, `SmartGroupAllocator` | Flexible berth allocation |
| Template Method | `Receipt`, `BookingReceipt`, `CancellationReceipt` | Consistent receipt generation |
| Observer | `PromotionObserver`, `CascadePromotionLogger` | Decoupled promotion notifications |

<details>
<summary><b>📚 SOLID Principles</b></summary>

<br>

| Principle | Application |
| :--- | :--- |
| **S** — Single Responsibility | Separate booking, charting, concurrency and UI responsibilities |
| **O** — Open/Closed | Extend allocation policies, coach types and receipt formats |
| **L** — Liskov Substitution | Interchangeable coach and receipt subclasses |
| **I** — Interface Segregation | Focused allocator, storage and observer contracts |
| **D** — Dependency Inversion | Core services depend on abstractions |

</details>

## 📦 Project Progress

<div align="center">

![Completed](https://img.shields.io/badge/Completed-2%2F8-16A34A?style=flat-square)
![In Progress](https://img.shields.io/badge/In_Progress-3%2F8-F59E0B?style=flat-square)
![Pending](https://img.shields.io/badge/Not_Started-3%2F8-64748B?style=flat-square)

</div>

| Deliverable | Artifact | Status |
| :--- | :--- | :--- |
| Core Java source | [`src/com/yatrax/`](src/com/yatrax/) | 🟠 In progress |
| Concurrency & Tatkal engine | [`service/`](src/com/yatrax/service/) | ⚪ Not started |
| Console application | [`ConsoleApp.java`](src/com/yatrax/ui/ConsoleApp.java) | ⚪ Not started |
| Web portal & REST API | [`web/`](web/) | ⚪ Not started |
| Receipts & persistence | [`tickets/`](tickets/) · [`storage/`](storage/) | 🟠 In progress |
| UML class diagram | [`uml.png`](docs/uml.png) | 🟢 Completed |
| System architecture | [`Architecture PDF`](docs/yatrax_architecture.pdf) | 🟢 Completed |
| Documentation & Git workflow | [`README.md`](README.md) | 🟠 In progress |

## 👥 Meet the Team

<div align="center">

**B.Tech · 2nd Year · CSE-1 · KL University, Vijayawada**

<table>
<tr>
<td align="center" width="33%">
<h3>Nishant Kumar</h3>
<code>2500031167</code><br><br>
<img src="https://img.shields.io/badge/Team_Lead-Architect-2563EB?style=flat-square" alt="Team Lead"><br><br>
Architecture &amp; Concurrency
</td>
<td align="center" width="33%">
<h3>Shivam Kumar</h3>
<code>2500032187</code><br><br>
<img src="https://img.shields.io/badge/Booking-Storage_Lead-16A34A?style=flat-square" alt="Booking Lead"><br><br>
Reservation &amp; Persistence
</td>
<td align="center" width="33%">
<h3>Kundan Kumar</h3>
<code>2500030888</code><br><br>
<img src="https://img.shields.io/badge/Chart_%26_Receipts-UI_Lead-9333EA?style=flat-square" alt="UI Lead"><br><br>
User Interface &amp; Services
</td>
</tr>
</table>

</div>

| Developer | Module ownership |
| :--- | :--- |
| Nishant Kumar | `enums/*`, `model/*`, `SeatLockManager`, `TatkalEngine`, `WebServer`, `Main`, `docs/uml.png` |
| Shivam Kumar | `exception/*`, `storage/*`, `SeatAllocator`, `SmartGroupAllocator`, `ReservationSystem` |
| Kundan Kumar | `receipt/*`, `PromotionObserver`, `ChartService`, `ConsoleApp`, `web/*` |

All members contribute to shared modules, integration, testing and debugging.

---

<div align="center">

**Yatra-X · AOOP Project P09**

Built with Core Java · Designed for concurrency

</div>
