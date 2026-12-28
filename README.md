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
<!-- ================= TEAM & RESPONSIBILITIES ================= -->

## 👥 Meet the Team

<div align="center">

![Institution](https://img.shields.io/badge/KL_University-Vijayawada-C8102E?style=for-the-badge)
![Batch](https://img.shields.io/badge/B.Tech-2nd_Year-2563EB?style=for-the-badge)
![Department](https://img.shields.io/badge/Department-CSE--1-7C3AED?style=for-the-badge)
![Team](https://img.shields.io/badge/Team_Size-3-16A34A?style=for-the-badge)

**Three Developers · One Vision · One Integrated System**

</div>

<br>

<table>
<tr>
<td align="center" width="33%">

### 👨‍💻 Nishant Kumar

`2500031167`

![Role](https://img.shields.io/badge/Team_Lead-Architect-2563EB?style=flat-square)

**Architecture & Concurrency**

</td>
<td align="center" width="33%">

### 👨‍💻 Shivam Kumar

`2500032187`

![Role](https://img.shields.io/badge/Booking-Storage_Lead-16A34A?style=flat-square)

**Reservation & Persistence**

</td>
<td align="center" width="33%">

### 👨‍💻 Kundan Kumar

`2500030888`

![Role](https://img.shields.io/badge/Chart_&_Receipts-UI_Lead-9333EA?style=flat-square)

**User Interface & Services**

</td>
</tr>
</table>

### 🛠️ Module Ownership & Contributions

| Developer | Primary Responsibilities | Owned & Contributed Modules |
| :--- | :--- | :--- |
| 🔵 **Nishant Kumar** | System Architecture, Concurrency & Tatkal | `enums/*` · `model/*` · `SeatLockManager` · `TatkalEngine` · `WebServer` · `Main` · `docs/uml.png` |
| 🟢 **Shivam Kumar** | Booking Logic, Allocation & Persistence | `exception/*` · `storage/*` · `SeatAllocator` · `SmartGroupAllocator` · `ReservationSystem` |
| 🟣 **Kundan Kumar** | Chart Preparation, Receipts & User Experience | `receipt/*` · `PromotionObserver` · `ChartService` · `ConsoleApp` · `web/*` |

> [!NOTE]
> All three team members also contributed partially to shared modules,
> integration, debugging, testing, and collaborative development.

---

<!-- ================= PROJECT DELIVERABLES ================= -->

## 📦 Project Deliverables

<div align="center">

![Progress](https://img.shields.io/badge/Project_Progress-100%25-22C55E?style=for-the-badge)
![Deliverables](https://img.shields.io/badge/Deliverables-8%2F8_Completed-16A34A?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Dependencies](https://img.shields.io/badge/External_Dependencies-0-2563EB?style=for-the-badge)

</div>

### 📊 Project at a Glance

<table>
<tr>
<td align="center" width="25%">
<h1>8/8</h1>
<b>Deliverables Completed</b>
</td>
<td align="center" width="25%">
<h1>6</h1>
<b>GoF Design Patterns</b>
</td>
<td align="center" width="25%">
<h1>2</h1>
<b>User Interfaces</b>
</td>
<td align="center" width="25%">
<h1>0</h1>
<b>Double Bookings*</b>
</td>
</tr>
</table>

<sub>*Based on the automated concurrency audit.</sub>

### 📋 Deliverable Checklist

| # | Deliverable | Artifact / Source | Status |
| :---: | :--- | :--- | :---: |
| 01 | ☕ **Core Java Source Code** | [`src/com/yatrax/`](src/com/yatrax/) | 🟠 In progress |
| 02 | ⚡ **Concurrency & Tatkal Engine** | [`service/`](src/com/yatrax/service/) | ❌ Not started |
| 03 | 🖥️ **Console Application** | [`ConsoleApp.java`](src/com/yatrax/ui/ConsoleApp.java) | ❌ Not Started |
| 04 | 🌐 **Web Portal & REST API** | [`web/`](web/) |❌ Not started |
| 05 | 🧾 **Receipts & Persistence** | [`tickets/`](tickets/) · [`storage/`](storage/) |🟠 In progress|
| 06 | 📐 **UML Class Diagram** | [`uml.png`](docs/uml.png) | 🟢 Completed |
| 07 | 🏗️ **System Architecture** | [`Architecture PDF`](docs/yatrax_architecture.pdf) | 🟢 Completed |
| 08 | 📚 **Documentation & Git Workflow** | [`README.md`](README.md) | 🟠 In Progress |

---

### 🔍 Detailed Deliverable Breakdown

<details>
<summary><b>01 · ☕ Core Java 17+ Source Code</b></summary>

<br>

**Source:** [`src/com/yatrax/`](src/com/yatrax/)

- Complete modular Java codebase.
- Implementation of SOLID principles.
- Six Gang of Four (GoF) design patterns.
- Zero external library dependencies.
- Object-oriented system architecture.

**Status:** ✅ Completed

</details>

<details>
<summary><b>02 · ⚡ Concurrency & Tatkal Engine</b></summary>

<br>

**Source Files:**

- [`SeatLockManager.java`](src/com/yatrax/service/SeatLockManager.java)
- [`TatkalEngine.java`](src/com/yatrax/service/TatkalEngine.java)

**Key Features:**

- Per-coach fair locking using `ReentrantLock(true)`.
- 30-second temporary seat-lock daemon.
- Bounded `ThreadPoolExecutor`.
- Concurrent Tatkal booking simulation.
- Automated double-booking audit.

> [!TIP]
> The automated concurrency audit reports zero double bookings.

**Status:** ✅ Completed

</details>

<details>
<summary><b>03 · 🖥️ Interactive Console Application</b></summary>

<br>

**Source:** [`ConsoleApp.java`](src/com/yatrax/ui/ConsoleApp.java)

| Feature | Availability |
| :--- | :---: |
| ANSI-colored menu-driven interface | ✅ |
| Ticket booking | ✅ |
| PNR enquiry | ✅ |
| Ticket cancellation | ✅ |
| Chart preparation | ✅ |
| ASCII coach visualization | ✅ |
| Tatkal simulation | ✅ |

**Status:** ✅ Completed

</details>

<details>
<summary><b>04 · 🌐 Live Web Portal & REST API</b></summary>

<br>

**Source Files:**

- [`WebServer.java`](src/com/yatrax/ui/WebServer.java)
- [`web/`](web/)

**Key Features:**

- Java built-in `HttpServer`.
- JSON-based REST APIs.
- Responsive frontend.
- Interactive 3D coach maps.
- Flippable electronic tickets.

**Local Application:** [localhost:8080](http://localhost:8080)

**Status:** ✅ Completed

</details>

<details>
<summary><b>05 · 🧾 Automated Receipts & Persistence</b></summary>

<br>

| Artifact | Purpose |
| :--- | :--- |
| `tickets/BOOK_<PNR>.txt` | Booking confirmation receipt |
| `tickets/CANCEL_<ID>.txt` | Cancellation and refund receipt |
| `storage/*` | Persistent reservation data |

**Key Features:**

- Template Method design pattern.
- Automated booking receipt generation.
- Automated cancellation and refund receipts.
- File-backed persistence across application restarts.

**Status:** ✅ Completed

</details>

<details>
<summary><b>06 · 📐 UML Class Diagram</b></summary>

<br>

**Artifact:** [`docs/uml.png`](docs/uml.png)

The UML class diagram illustrates:

- Class relationships.
- Inheritance hierarchies.
- Associations and dependencies.
- Design pattern participants.
- Interactions between system modules.

<div align="center">

<img src="docs/uml.png" alt="YatraX UML Class Diagram" width="95%">

</div>

**Status:** ✅ Completed

</details>

<details>
<summary><b>07 · 🏗️ System Architecture Document</b></summary>

<br>

**Artifact:** [`yatrax_architecture.pdf`](docs/yatrax_architecture.pdf)

- End-to-end layered architecture.
- Dual-interface integration.
- Core reservation facade.
- Subsystem design patterns.
- Component responsibilities and interactions.

[📄 View System Architecture Document](docs/yatrax_architecture.pdf)

**Status:** ✅ Completed

</details>

<details>
<summary><b>08 · 📚 Documentation & Collaborative Git Workflow</b></summary>

<br>

**Artifact:** [`README.md`](README.md)

- Comprehensive project overview.
- Real-world problems addressed.
- Build and execution instructions.
- Collaborative branch-based development.
- GitHub pull request workflow.
- Integration into the `main` branch.

**Status:** ✅ Completed

</details>

---

<div align="center">

### 🏆 Project Completion Status

![Completed](https://img.shields.io/badge/All_Deliverables-Completed-success?style=for-the-badge&logo=github)

**████████████████████ 100%**

---

### 🚆 YatraX

**Designed with SOLID Principles.**  
**Engineered for Concurrency.**  
**Built for a Better Reservation Experience.**

Made with ❤️ by Team YatraX

**KL University, Vijayawada | B.Tech CSE**

</div>

## 🛠️ Technology Stack, Design Patterns & SOLID Principles

### 1. Frontend & Interface Technologies

| Layer | Technology / Implementation | Key Highlights |
| :--- | :--- | :--- |
| **Web Frontend** | Vanilla HTML5, CSS3, ES6+ JavaScript | Zero external frameworks or build tools; 100% offline-ready |
| **3D & Motion UI** | CSS3 3D Transforms, `IntersectionObserver` | Interactive 3D Coach Seat Map, flippable E-Ticket pass, scroll-reveal & parallax hero |
| **CLI Interface** | ANSI-colored Console (`ConsoleApp.java`) | Shares the same thread-safe Java 17 backend as the web portal |
| **Concurrency Core** | `ReentrantLock(true)`, `ScheduledExecutorService`, `ThreadPoolExecutor` | Fair FIFO locking, 30s lock cleanup daemon, bounded Tatkal worker pool |

### 2. Java Design Patterns (GoF)

| Pattern | Category | Implementation | Role in Yatra-X |
| :--- | :--- | :--- | :--- |
| **Singleton** | Creational | `ReservationSystem` | Single shared engine managing trains, tickets, and persisted state across CLI & Web |
| **Factory Method** | Creational | `CoachFactory` | Creates `SleeperCoach`, `ThirdACCoach`, and `SecondACCoach` from `CoachClass` |
| **Builder** | Creational | `Ticket.Builder` | Step-by-step `Ticket` assembly (PNR, segments, passengers, fare, payment, upgrade flag) |
| **Strategy** | Behavioral | `SeatAllocator` → `SmartGroupAllocator` | Swappable berth allocation with adjacent group seating and segment-overlap checks |
| **Template Method** | Behavioral | `Receipt` → `BookingReceipt`, `CancellationReceipt` | Fixed formatting & `.txt` save flow (`generateAndSave()`) with custom headers/bodies |
| **Observer** | Behavioral | `PromotionObserver` → `CascadePromotionLogger` | Decoupled live logs for `RAC → CNF`, `WL → RAC`, and auto-upgrades from `ChartService` |

### 3. SOLID Principles

- **S — Single Responsibility (SRP):** Focused ownership across `ReservationSystem` (booking state), `ChartService` (cancellations, charting & upgrades), `SeatLockManager` (30s locks & daemon), `TatkalEngine` (stress test), `WebServer` (HTTP/JSON), and `ConsoleApp` (CLI).
- **O — Open/Closed (OCP):** Core engines stay closed to edits while supporting new `Coach` tiers, `Receipt` formats, or `SeatAllocator` policies.
- **L — Liskov Substitution (LSP):** Concrete coaches and receipts safely substitute for `Coach` and `Receipt` without altering behavior.
- **I — Interface Segregation (ISP):** Lean contracts (`SeatAllocator`, `StorageService`, `PromotionObserver`) avoid unused method implementations.
- **D — Dependency Inversion (DIP):** High-level coordinators (`ReservationSystem`, `ChartService`) depend on abstractions rather than `FileStorageService`, `SmartGroupAllocator`, or `CascadePromotionLogger`.

---

## 🏗️ System Architecture

```text
                ┌────────────────────────────────────────────────────┐
                │              ENTRY & INTERFACE LAYER               │
                │  ConsoleApp (CLI)  •  WebServer (HttpServer :8080) │
                └──────────────────────────┬─────────────────────────┘
                                           │
                                           ▼
                ┌────────────────────────────────────────────────────┐
                │       CORE COORDINATOR  →  ReservationSystem       │
                │     Singleton Facade  •  Trains, PNR & Pricing     │
                └──────────────────────────┬─────────────────────────┘
                                           │
            ┌──────────────────────────────┼──────────────────────────────┐
            ▼                              ▼                              ▼
┌───────────────────────┐      ┌───────────────────────┐      ┌───────────────────────┐
│    Seat Allocation    │      │ Concurrency & Tatkal  │      │  Charting & Cascades  │
│   Strategy Pattern    │      │  Fair ReentrantLock   │      │   Observer Pattern    │
│  SmartGroupAllocator  │      │  SeatLock & Tatkal    │      │   RAC→CNF & Upgrade   │
└───────────────────────┘      └───────────────────────┘      └───────────────────────┘

┌───────────────────────┐      ┌───────────────────────┐      ┌───────────────────────┐
│   Domain & Coaches    │      │   E-Ticket Receipts   │      │      Persistence      │
│   Factory & Builder   │      │    Template Method    │      │     DIP Interface     │
│  CoachFactory/Ticket  │      │ Booking & Cancel .txt │      │  FileStorageService   │
└───────────────────────┘      └───────────────────────┘      └───────────────────────┘