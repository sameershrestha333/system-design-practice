# System Design Practice — HLD & LLD

A hands-on learning repository for high-level system design,
low-level design, Java OOP, SOLID principles, and design patterns.

My focus is on understanding requirements, explaining design
tradeoffs, building implementations, and documenting what I learn.

> **Status:** Learning in progress. Topics and exercises are
> marked complete as notes, diagrams, and implementations are added.

## Contents

- [HLD vs. LLD](#hld-vs-lld)
- [Tools](#tools)
- [Repository Structure](#repository-structure)
- [LLD Roadmap](#lld-roadmap)
- [LLD Exercises](#lld-exercises)
- [HLD Roadmap](#hld-roadmap)
- [HLD Case Studies](#hld-case-studies)
- [Practice Approach](#practice-approach)
- [Running the Code](#running-the-code)

## HLD vs. LLD

| Area | High-Level Design | Low-Level Design |
|------|-------------------|------------------|
| Focus | Overall architecture | Detailed class and module design |
| Building blocks | Services, databases, caches, and queues | Classes, interfaces, methods, and data structures |
| Key concerns | Scalability, performance, and reliability | Correctness, maintainability, testability, and extensibility |
| Deliverables | Architecture diagrams and design tradeoffs | Class diagrams, code, and tests |

Both levels work together to turn requirements into a working system.

## Tools

| Tool | Purpose |
|------|---------|
| Java | OOP, design patterns, and coding exercises |
| IntelliJ IDEA | Development and debugging |
| Git & GitHub | Version control and learning progress |
| Excalidraw | Architecture and class diagrams |
| Markdown | Notes, requirements, and design decisions |

## Repository Structure

The repository will grow as topics and exercises are added.

```text
system-design-practice/
├── src/
│   ├── Main.java
│   └── lld/
│       ├── concurrency/basics/
│       ├── designpattern/
│       ├── entity/
│       ├── oop/
│       ├── problems/
│       │   ├── elevator/
│       │   ├── filesystem/
│       │   ├── notification/
│       │   ├── parkinglot/
│       │   └── snakeandladder/
│       └── solid/
├── docs/
│   ├── hld/
│   │   └── README.md
│   └── lld/
│       └── diagrams/
└── README.md
```

## LLD Roadmap

### Foundations

- [ ] Java basics
- [x] [Four Pillars of OOP](#four-pillars-of-oop-class-diagram) — abstraction, encapsulation, inheritance, and polymorphism
- [x] [Encapsulation](#encapsulation-class-diagram) — protect kiosk sales history
- [x] [Composition Over Inheritance](#composition-over-inheritance-class-diagram) — delegate kiosk payments to Adyen or PAX
- [ ] Class relationships — association, aggregation, and composition
- [ ] Interfaces and abstract classes
- [ ] UML class diagrams
- [ ] SOLID principles
- [ ] Dependency Inversion Principle
- [ ] Dependency Injection

### Creational Design Patterns

- [x] [Singleton](src/lld/designpattern/creational/singleton/)
- [x] [Builder](src/lld/designpattern/creational/builder/)
- [ ] Factory
- [ ] Factory Method
- [ ] Abstract Factory

### Structural Design Patterns

- [ ] Decorator
- [x] [Composite](src/lld/problems/filesystem/) — file/folder example
- [ ] Adapter
- [ ] Facade
- [ ] Proxy

### Behavioral Design Patterns

- [ ] Observer
- [ ] State — ATM example
- [ ] Chain of Responsibility

### Supporting Skills

- [x] [Concurrency Basics — Phase 1A](src/lld/concurrency/basics/) — Thread, Runnable and lambda expressions
- [x] [Concurrency Basics — Phase 1B](#concurrency-basics--phase-1b) — Thread lifecycle, `sleep()` and `join()`
- [x] [Concurrency Basics — Phase 1C](#concurrency-basics--phase-1c) — Shared counter, race conditions and lost updates
- [x] [Concurrency Basics — Phase 1D](#concurrency-basics--phase-1d) — Critical section and `synchronized`
- [x] [Concurrency Basics — Phase 1E](#concurrency-basics--phase-1e) — Thread-safe increments with `AtomicInteger`
- [x] [Concurrency Basics — Phase 1F](#concurrency-basics--phase-1f) — Explicit locking with `ReentrantLock`
- [x] [Concurrency Basics — Phase 1G](#concurrency-basics--phase-1g) — Limit concurrent access with `Semaphore`
- [x] [Concurrency Basics — Phase 1H](#concurrency-basics--phase-1h) — Producer and consumer with `wait()` and `notifyAll()`
- [x] [Concurrency Basics — Phase 1I](#concurrency-basics--phase-1i) — Producer and consumer with `BlockingQueue`
- [x] [Concurrency Basics — Phase 1J](#concurrency-basics--phase-1j) — Thread pools and `ExecutorService`
- [x] [Concurrency Basics — Phase 1K](#concurrency-basics--phase-1k) — `Callable` and `Future`
- [x] [Concurrency Basics — Phase 1L](#concurrency-basics--phase-1l) — `CompletableFuture` and `exceptionally()`
- [x] [Concurrency Basics — Phase 1M](#concurrency-basics--phase-1m) — Deadlock and deadlock prevention
- [x] [Concurrency Basics — Phase 1N](#concurrency-basics--phase-1n) — `volatile` and memory visibility
- [x] [Concurrency Basics — Phase 1O](#concurrency-basics--phase-1o) — `ReadWriteLock` and shared menu prices
- [x] [Concurrency Basics — Phase 1P](#concurrency-basics--phase-1p) — `ConcurrentHashMap` and parking reservations
- [x] [Concurrency Basics — Phase 1Q](#concurrency-basics--phase-1q) — `CountDownLatch` and order pickup
- [x] [Concurrency Basics — Phase 1R](#concurrency-basics--phase-1r) — Virtual threads and order status checks (Java 21)
- [ ] Data structures and algorithms
- [ ] Schema design
- [ ] Testing and edge cases
- [ ] Refactoring
- [ ] Machine-coding practice

## LLD Exercises

- [x] [Four Pillars of OOP](src/lld/oop/pillars/) — Simulate kiosk payments with Adyen and PAX.
  Run [PaymentDemo](src/lld/oop/pillars/demo/PaymentDemo.java) in IntelliJ to see each provider process a payment, report its status, and print a receipt.

- [x] [Encapsulation](src/lld/oop/pillars/encapsulation/) — Add kiosk transactions and read an unmodifiable snapshot.
  Run [SalesHistoryDemo](src/lld/oop/pillars/encapsulation/SalesHistoryDemo.java) in IntelliJ to see the transaction IDs.
- [x] [Composition Over Inheritance](src/lld/oop/pillars/compositionoverinheritance/) — Choose a payment processor and receipt format independently.
  Run [PaymentProcessorDemo](src/lld/oop/pillars/compositionoverinheritance/PaymentProcessorDemo.java) in IntelliJ to see Adyen with a paper receipt and PAX with a digital receipt.

- [x] [Snake and Ladder](src/lld/problems/snakeandladder/) — Players take turns rolling a die. A single `HashMap` stores both snakes and ladders. The first player to land exactly on 100 wins.
  Run [SnakeAndLadderDemo](src/lld/problems/snakeandladder/demo/SnakeAndLadderDemo.java) in IntelliJ to play a sample game with Sam and Pam.

- [x] [File System](src/lld/problems/filesystem/) — Create directories and files in memory, read and write text, list directory contents, and delete files or entire directory trees using absolute paths.
  Run [FileSystemDemo](src/lld/problems/filesystem/demo/FileSystemDemo.java) in IntelliJ to create nested folders, calculate their total size, and delete the tree.

- [x] [Parking Lot](src/lld/problems/parkinglot/) — Assign the first available spot matching the vehicle type, issue a ticket, and release the spot at exit.
  Run [ParkingLotDemo](src/lld/problems/parkinglot/demo/ParkingLotDemo.java) in IntelliJ. M102 reuses the spot M101 freed. M103 is turned away because the only motorcycle spot is occupied.

- [x] [Elevator System](src/lld/problems/elevator/) — Assign the nearest elevator to a pickup and serve floor requests in first-in, first-out (FIFO) order.
  Run [ElevatorDemo](src/lld/problems/elevator/demo/ElevatorDemo.java) in IntelliJ. The selected elevator picks up a passenger on floor 3 and takes them to floor 8.

- [x] [Notification System](src/lld/problems/notification/) — Select a strategy for each preferred channel. Log email and SMS delivery and retry email on I/O failures.
  Run [NotificationServiceDemo](src/lld/problems/notification/demo/NotificationServiceDemo.java) in IntelliJ. Compare the log messages around Sameer's email with the single line for Alex's push notification.

- [ ] LRU cache
- [ ] Rate limiter
- [ ] Payment system
- [ ] Booking system
- [ ] Splitwise
- [ ] Chess
- [ ] Food delivery application
- [ ] Vending machine
- [ ] Task scheduler

### Four Pillars of OOP class diagram

```mermaid
classDiagram
    class PaymentProcessor {
        <<abstract>>
        -boolean paid
        #markPaid() void
        +isPaid() boolean
        +pay(int amount) void*
        +printReceipt() void
    }
    class AdyenProcessor {
        +pay(int amount) void
    }
    class PaxProcessor {
        +pay(int amount) void
    }
    PaymentProcessor <|-- AdyenProcessor
    PaymentProcessor <|-- PaxProcessor
```

| Pillar | Kiosk payment example |
| --- | --- |
| Abstraction | The abstract `pay(int amount)` method hides how each provider processes a payment. |
| Encapsulation | `paid` is private. Providers call `markPaid()` to update it, and callers use `isPaid()` to check it. |
| Inheritance | Both processors inherit `printReceipt()`, which prints only after payment. |
| Polymorphism | The same `PaymentProcessor` reference calls the Adyen or PAX implementation of `pay()` at runtime. |

### Encapsulation class diagram

```mermaid
classDiagram
    class SalesHistory {
        -List~String~ transactions
        +addTransaction(String txn) void
        +getTransactions() List~String~
    }
```

| Method | How it protects sales history |
|--------|-------------------------------|
| `addTransaction(txn)` | Adds a transaction ID to the private list. |
| `getTransactions()` | Uses `List.copyOf()` to return an unmodifiable snapshot. Later sales appear only in a new snapshot. |

### Composition Over Inheritance class diagram

```mermaid
classDiagram
    class CheckoutService {
        -PaymentProcessor paymentProcessor
        -PrintService printService
        +CheckoutService(PaymentProcessor paymentProcessor, PrintService printService)
        +checkout(int amount) void
    }
    class PaymentProcessor {
        <<interface>>
        +pay(int amount) void
    }
    class AdyenPayment {
        +pay(int amount) void
    }
    class PaxPayment {
        +pay(int amount) void
    }
    class PrintService {
        <<enumeration>>
        PAPER
        DIGITAL
        +printReceipt() void
    }
    CheckoutService --> PaymentProcessor : delegates payment
    CheckoutService --> PrintService : requests receipt
    PaymentProcessor <|.. AdyenPayment
    PaymentProcessor <|.. PaxPayment
```

| Concept | Kiosk example |
|--------------|---------------|
| Association (solid arrow) | `CheckoutService` holds references to the processor and print service supplied through its constructor. |
| Implementation (dashed line, hollow triangle) | `AdyenPayment` and `PaxPayment` implement the `PaymentProcessor` interface. |
| Low coupling | Checkout calls `PaymentProcessor.pay()`. Either provider works with either receipt format. |
| High cohesion | Each provider handles its own payment logic. `PrintService` handles receipts. `CheckoutService` coordinates the two steps. |

### Snake and Ladder class diagram

![Snake and Ladder class diagram showing Game with multiple players, one board and one die](docs/lld/diagrams/problems/snake-and-ladder.png)

`Board.jumps` maps a starting square to its destination using `Map<Integer, Integer>`. A ladder takes a player from 9 to 31, and a snake takes a player from 17 to 7.

### File System class diagram

```mermaid
classDiagram
    class FileSystemNode {
        <<abstract>>
        -String name
        -Directory parent
        +getSize() int*
    }
    class File {
        -String content
        +read() String
        +write(String content)
        +getSize() int
    }
    class Directory {
        -Map children
        ~addChild(FileSystemNode node)
        +getChild(String name) FileSystemNode
        ~removeChild(String name)
        +listNames() List~String~
        +isEmpty() boolean
        +getSize() int
    }
    class FileSystem {
        -Directory root
        +mkdir(String path)
        +createFile(String path)
        +read(String path) String
        +write(String path, String content)
        +ls(String path) List~String~
        +getSize(String path) int
        +delete(String path, boolean recursive)
    }
    FileSystemNode <|-- File
    FileSystemNode <|-- Directory
    Directory "0..1" *-- "0..*" FileSystemNode : children
    FileSystem "1" *-- "1" Directory : root
```

The Composite pattern lets files and directories share `getSize()`. A file returns its Java string length. A directory sums its children's sizes recursively. In the demo, `Hello` and `Java` give `/Documents` a total size of **9**.

Each directory uses a `HashMap` to look up children by name. Deleting a non-empty directory requires `recursive = true`.

### Parking Lot class diagram

```mermaid
classDiagram
    class ParkingLot {
        -List~ParkingSpot~ parkingSpots
        -Map activeTicketsMap
        -int hourlyRate
        +parkVehicle(Vehicle vehicle) Ticket
        +exitVehicle(String ticketId) int
    }
    class ParkingSpot {
        -String id
        -VehicleType vehicleType
        -boolean available
        +canPark(Vehicle vehicle) boolean
        +isAvailable() boolean
        +setAvailable(boolean available)
    }
    class Vehicle {
        -String licensePlate
        -VehicleType vehicleType
    }
    class Ticket {
        <<record>>
        String id
        Vehicle vehicle
        long entryTime
        ParkingSpot spot
    }
    class VehicleType {
        <<enumeration>>
        MOTORCYCLE
        CAR
        LARGE_VEHICLE
    }
    ParkingLot "1" o-- "0..*" ParkingSpot : manages
    ParkingLot "1" --> "0..*" Ticket : tracks active tickets
    Ticket --> Vehicle : issued for
    Ticket --> ParkingSpot : assigned spot
    Vehicle --> VehicleType
    ParkingSpot --> VehicleType
```

`ParkingLot` stores active tickets in a `HashMap` keyed by UUID string. At exit, it removes the ticket so it cannot be reused.

The demo charges $10 per hour. `Math.ceilDiv` rounds partial hours up, so 90 minutes costs $20.

### Elevator System class diagram

```mermaid
classDiagram
    class ElevatorController {
        -List~Elevator~ elevatorList
        +requestElevator(int floor) Elevator
        +step() void
    }
    class Elevator {
        -int currentFloor
        -Direction direction
        -Queue~Integer~ requestList
        +getCurrentFloor() int
        +getDirection() Direction
        +addRequest(int floor) void
        -updateDirection() void
        +step() void
    }
    class Direction {
        <<enumeration>>
        UP
        DOWN
        IDLE
    }
    ElevatorController "1" o-- "1..*" Elevator : manages
    Elevator --> Direction : has
```

Each call to `ElevatorController.step()` moves every active elevator one floor toward the first request in its queue. When the queue is empty, the elevator becomes `IDLE`.

### Notification System class diagram

**Phase 2C — Strategy + Simple Factory + Logging and Retry Decorators**

```mermaid
classDiagram
    class NotificationService {
        +notifyUser(User user, String message) void
    }
    class NotificationFactory {
        -Map notificationFactoryMap$
        -NotificationFactory()
        +getInstance(ChannelType channelType) NotificationStrategy$
    }
    class User {
        <<record>>
        -String name
        -List~ChannelType~ channelTypes
    }
    class ChannelType {
        <<enumeration>>
        SMS
        EMAIL
        PUSH
    }
    class NotificationStrategy {
        <<interface>>
        +getChannelType() ChannelType
        +send(User user, String message) void
    }
    class LoggingDecorator {
        -NotificationStrategy notificationStrategy
        +getChannelType() ChannelType
        +send(User user, String message) void
    }
    class RetryDecorator {
        -NotificationStrategy notificationStrategy
        +getChannelType() ChannelType
        +send(User user, String message) void
    }
    NotificationStrategy <|.. RetryDecorator
    RetryDecorator o-- "1" NotificationStrategy : wraps
    NotificationStrategy <|.. LoggingDecorator
    LoggingDecorator o-- "1" NotificationStrategy : wraps
    NotificationService ..> NotificationFactory : looks up sender
    NotificationService ..> NotificationStrategy : calls send
    NotificationFactory o-- "0..*" NotificationStrategy : stores
    NotificationFactory ..> ChannelType : uses as key
    NotificationService ..> User : notifies
    User --> "0..*" ChannelType : prefers
    NotificationStrategy ..> ChannelType : returns
    NotificationStrategy ..> User : uses
    NotificationStrategy <|.. EmailNotification
    NotificationStrategy <|.. SmsNotification
    NotificationStrategy <|.. PushNotification
```

For each channel in `user.channelTypes()`, `NotificationService` calls `NotificationFactory.getInstance(channelType)` and then `send()`. The factory configures each channel independently.

| Channel | Call order |
| --- | --- |
| Email | `LoggingDecorator` → `RetryDecorator` → `EmailNotification` |
| SMS | `LoggingDecorator` → `SmsNotification` |
| Push | `PushNotification` |

Both decorators implement `NotificationStrategy` and wrap one strategy. For email, the outer decorator logs once when sending starts. The inner decorator retries an `UncheckedIOException` up to twice (**three attempts total**). If the third attempt fails, it rethrows the exception and the outer decorator skips the success message.

The demo sender succeeds immediately. To see retries, use a test sender that throws `UncheckedIOException` on its first two calls.

### Concurrency Basics — Phase 1A

Run [ConcurrencyConceptsDemo](src/lld/concurrency/basics/demo/ConcurrencyConceptsDemo.java) in IntelliJ. The main thread starts four workers. Follow each arrow to see which code runs on each worker.

```mermaid
flowchart TD
    M["main()"] -->|start| A["t1"]
    M -->|start| B["t2"]
    M -->|start| C["t3"]
    M -->|start| D["lambdaThread"]
    A --> T["MyThread.run()"]
    B --> R["MyTask.run() on the same task object"]
    C --> R
    D --> L["Runnable defined by a lambda"]
```

- **Thread** — `t1` runs the overridden `MyThread.run()`.
- **Runnable** — `t2` and `t3` each execute the same `MyTask` instance. It has no mutable fields.
- **Lambda** — A lambda supplies the fourth worker's `Runnable` without a separate class.

`start()` lets the caller continue without waiting, so worker output can appear in any order. Try replacing `t1.start()` with `t1.run()` to see the task print `main`. Restore `start()` afterward. Calling `start()` twice on the same thread throws `IllegalThreadStateException`.

### Concurrency Basics — Phase 1B

Run each demo in IntelliJ and watch which thread waits.

| Demo | What to observe |
|---|---|
| [ThreadSleepDemo](src/lld/concurrency/basics/demo/ThreadSleepDemo.java) | The email worker sleeps for two seconds. The main thread can finish first. |
| [ThreadJoinDemo](src/lld/concurrency/basics/demo/ThreadJoinDemo.java) | Email and SMS can finish in either order. The completion message comes last. |
| [ThreadLifeCycleDemo](src/lld/concurrency/basics/demo/ThreadLifeCycleDemo.java) | Check the worker's state before starting it, during execution and after joining it. |

#### Thread lifecycle

Java uses `RUNNABLE` for both running and ready to run. The diagram shows common transitions across all six states. The demo does not exercise lock contention.

```mermaid
stateDiagram-v2
    [*] --> NEW
    NEW --> RUNNABLE : start()
    RUNNABLE --> BLOCKED : monitor busy
    BLOCKED --> RUNNABLE : lock acquired
    RUNNABLE --> WAITING : join on a live thread
    WAITING --> RUNNABLE : target finishes
    RUNNABLE --> TIMED_WAITING : sleep()
    TIMED_WAITING --> RUNNABLE : delay ends
    RUNNABLE --> TERMINATED : run ends
```

#### Execution flow — sleep and join

In a typical run of `ThreadLifeCycleDemo`, the worker sleeps for five seconds. Meanwhile, `main` pauses briefly to sample the worker's state, then waits for it to finish.

```mermaid
sequenceDiagram
    participant M as main
    participant W as Worker t1
    M->>W: start()
    Note over W: sleep(5000) — TIMED_WAITING
    Note over M: sleep(500)
    M->>M: Read t1.getState()
    Note over M: t1.join() — WAITING while t1 is alive
    Note over W: run() ends — TERMINATED
    W-->>M: join() returns
    M->>M: Read TERMINATED
```

**Interview takeaway** — Use `sleep()` for a delay and `join()` to wait for completion. Scheduling is unpredictable, so the 500 ms pause cannot guarantee which state `getState()` will report.

#### Execution flow — two independent tasks

```mermaid
flowchart TD
    M["main starts both workers"] --> E["emailThread"]
    M --> S["smsThread"]
    E --> A["Email sent"]
    S --> B["SMS sent"]
    A --> J["Both join calls have returned"]
    B --> J
    J --> C["main prints All notifications completed"]
```

Starting both workers before joining either lets their work overlap. Joining the email worker before starting SMS would make the tasks run one after the other.

### Concurrency Basics — Phase 1C

Run [RaceConditionDemo](src/lld/concurrency/basics/demo/RaceConditionDemo.java) several times. Both workers increment the same [Counter](src/lld/concurrency/basics/Counter.java) 10,000 times each. The expected total is **20,000**.

#### Shared counter

```mermaid
flowchart TD
    M["main starts both workers"] --> A["t1 • 10,000 increments"]
    M --> B["t2 • 10,000 increments"]
    A --> C["One shared Counter"]
    B --> C
    C -->|After both joins return| R["main reads the final count"]
```

#### Lost update

`count++` reads, increments and writes the value. These steps can overlap across threads. Here both workers read 5 before either writes.

```mermaid
sequenceDiagram
    participant A as t1
    participant C as Shared counter
    participant B as t2
    C-->>A: Read 5
    C-->>B: Read 5
    A->>C: Write 6
    B->>C: Write 6
    Note over C: Expected 7, actual 6
```

**Interview takeaway** — `join()` makes the main thread wait for completion. It leaves `count++` unprotected, so even a run that prints 20,000 cannot prove thread safety.

### Concurrency Basics — Phase 1D

Run [SynchronizedRaceConditionDemo](src/lld/concurrency/basics/demo/SynchronizedRaceConditionDemo.java). Both workers increment the same [SynchronizedCounter](src/lld/concurrency/basics/SynchronizedCounter.java) 10,000 times each. After both workers finish, the count is **20,000**.

#### Synchronization

The critical section is `count++`. Both workers use the same counter object's lock, so only one can read, increment and write the value at a time.

```mermaid
flowchart TD
    A["t1"] --> L["Acquire the shared counter lock"]
    B["t2"] --> L
    L --> C["Critical section: count++"]
    C --> R["Release the lock"]
```

#### Execution

Replay the Phase 1C example starting at 5. Here `t1` gets the lock first, so `t2` reads 6 after `t1` releases it.

```mermaid
sequenceDiagram
    participant A as t1
    participant C as Shared counter
    participant B as t2
    A->>C: Acquire lock
    C-->>A: Read 5
    B->>C: Try to acquire lock
    Note over B: BLOCKED
    A->>C: Write 6 and release lock
    B->>C: Acquire lock
    C-->>B: Read 6
    B->>C: Write 7 and release lock
    Note over C: Expected 7, actual 7
```

**Interview takeaway** — `synchronized (this)` prevents lost updates. Both `join()` calls ensure that main reads the final count after both workers finish.

### Concurrency Basics — Phase 1E

Run [AtomicCounterDemo](src/lld/concurrency/basics/demo/AtomicCounterDemo.java). Both workers increment the same [AtomicCounter](src/lld/concurrency/basics/AtomicCounter.java) 10,000 times each. After both workers finish, the count is **20,000**.

#### AtomicInteger

Both workers call `incrementAndGet()` on one shared `AtomicInteger`. Each call updates the count in a single atomic operation, so neither worker can overwrite the other's increment.

```mermaid
flowchart TD
    A["t1 • 10,000 calls"] -->|incrementAndGet| C["Shared AtomicInteger"]
    B["t2 • 10,000 calls"] -->|incrementAndGet| C
    C -->|After both joins return| R["main reads 20,000"]
```

#### Execution

Start at 5 again. In this example, `t1` increments first. Either worker can go first, and both increments count.

```mermaid
sequenceDiagram
    participant A as t1
    participant C as Shared AtomicInteger
    participant B as t2
    Note over C: Initial value 5
    A->>C: incrementAndGet()
    C-->>A: Returns 6
    B->>C: incrementAndGet()
    C-->>B: Returns 7
    Note over C: Expected 7, actual 7
```

**Interview takeaway** — Use `AtomicInteger` for a single counter. Use a shared lock when several related updates must happen together. Separate calls to `get()` and `set()` can still lose an increment.

### Concurrency Basics — Phase 1F

Run [LockCounterDemo](src/lld/concurrency/basics/demo/LockCounterDemo.java). Both workers increment the same [LockCounter](src/lld/concurrency/basics/LockCounter.java) 10,000 times each. After both `join()` calls return, `main` reads **20,000**.

#### ReentrantLock

Both workers use the same lock. Only the worker holding it can execute `count++`. The `finally` block releases the lock even if the protected code throws an exception.

```mermaid
flowchart TD
    A["t1"] --> L["lock.lock()"]
    B["t2"] --> L
    L -->|Lock acquired| C["try: count++"]
    C --> R["finally: lock.unlock()"]
```

#### Execution

Start at 5 again. Here `t2` calls `lock()` while `t1` holds the lock. Once `t1` releases it, `t2` can increment the updated value.

```mermaid
sequenceDiagram
    participant A as t1
    participant L as Shared ReentrantLock
    participant B as t2
    A->>L: lock()
    L-->>A: Lock acquired
    B->>L: lock()
    Note over B: Waiting for the lock
    Note over A: Increment 5 to 6
    A->>L: unlock()
    L-->>B: Lock acquired
    Note over B: Increment 6 to 7
    B->>L: unlock()
    Note over A,B: Expected 7, actual 7
```

**Interview takeaway** — Use `synchronized` for simple critical sections. Choose `ReentrantLock` when you need more control, such as a timeout when acquiring the lock.

### Concurrency Basics — Phase 1G

Run [SemaphoreDemo](src/lld/concurrency/basics/demo/SemaphoreDemo.java). Three cars share one [ParkingArea](src/lld/concurrency/basics/ParkingArea.java) with **two spots**. Any two cars can park first. The third waits if both spots are taken.

#### Semaphore

Each permit in `Semaphore(2)` represents one parking spot. A car holds its permit while it sleeps for one second. The `finally` block returns the permit even if the sleep is interrupted.

```mermaid
flowchart TD
    A["Car arrives"] --> B["spots.acquire()"]
    B --> C{"Permit available?"}
    C -->|No| W["Wait for a permit"]
    C -->|Yes| P["Park with one permit"]
    W -->|Permit acquired| P
    P --> R["Leave and call spots.release() in finally"]
```

#### Execution

In this run, Car 3 parks as soon as Car 1 leaves. Car 2 can stay parked.

```mermaid
sequenceDiagram
    participant A as Car 1
    participant B as Car 2
    participant S as Semaphore
    participant C as Car 3
    Note over S: 2 permits available
    A->>S: acquire()
    S-->>A: Park (1 permit left)
    B->>S: acquire()
    S-->>B: Park (0 permits left)
    C->>S: acquire()
    Note over C: Waiting for a spot
    A->>S: release()
    S-->>C: Park (0 permits left)
    B->>S: release()
    C->>S: release()
    Note over S: 2 permits available again
```

**Interview takeaway** — Use `ReentrantLock` when only one thread may enter a critical section. Use `Semaphore` to limit how many threads can use a resource at once.

### Concurrency Basics — Phase 1H

Run [ProducerConsumerDemo](src/lld/concurrency/basics/demo/ProducerConsumerDemo.java). The kiosk produces **six orders**. The kitchen takes them in FIFO order (1 through 6) from a shared [OrderBuffer](src/lld/concurrency/basics/OrderBuffer.java) that holds **two orders** at most.

#### Producer and consumer

Both methods synchronize on the same buffer. The producer waits only when the queue is full. The consumer can take an order as soon as one is available and it holds the lock.

```mermaid
flowchart TD
    P["Producer: put(order)"] --> F{"Buffer full?"}
    F -->|Yes| W["Wait for space"]
    W -->|Reacquire lock| F
    F -->|No| A["Add order at the back"]
    C["Consumer: take()"] --> E{"Buffer empty?"}
    E -->|Yes| V["Wait for an order"]
    V -->|Reacquire lock| E
    E -->|No| R["Remove oldest order"]
    A --> N["notifyAll()"]
    R --> N
```

#### Execution

In this example, the kitchen takes order 1 before the kiosk adds order 2. In another run, the kiosk could acquire the lock again first and fill both slots.

```mermaid
sequenceDiagram
    participant P as Kiosk
    participant B as OrderBuffer
    participant C as Kitchen
    C->>B: take()
    Note over C: Empty buffer, wait and release lock
    P->>B: put(1)
    B-->>C: notifyAll()
    Note over P: put(1) returns and releases the lock
    Note over C: Reacquire lock and recheck queue
    B-->>C: take() returns order 1
    P->>B: put(2)
    Note over B: Only order 2 remains
```

**Interview takeaway** — `wait()` releases the monitor. `notifyAll()` wakes waiting threads without handing over the lock. Each thread must reacquire it and recheck its condition in a `while` loop.

### Concurrency Basics — Phase 1I

Run [BlockingQueueDemo](src/lld/concurrency/basics/demo/BlockingQueueDemo.java). The kiosk sends **six orders** through an `ArrayBlockingQueue` with **two slots**. The kitchen takes orders 1 through 6 in FIFO order and spends one second preparing each one.

#### BlockingQueue

The queue handles the waiting and notification we wrote by hand in Phase 1H. The kiosk waits for space when the queue is full. The kitchen waits for an order when the queue is empty.

```mermaid
flowchart LR
    P["Kiosk"] -->|"put() waits if full"| Q["FIFO queue: 2 slots"]
    Q -->|"take() waits if empty"| C["Kitchen"]
    C --> D["Prepare order"]
```

#### Execution

Here the kiosk fills both slots before the kitchen starts. Taking order 1 frees a slot immediately, so the kiosk can add order 3 while the kitchen prepares order 1.

```mermaid
sequenceDiagram
    participant P as Kiosk
    participant Q as ArrayBlockingQueue
    participant C as Kitchen
    P->>Q: put(1)
    P->>Q: put(2)
    Note over Q: Full with orders 1 and 2
    P->>Q: put(3)
    Note over P: Waiting for space
    C->>Q: take()
    Q-->>C: Order 1
    Note over C: Prepare order 1
    Q-->>P: put(3) completes
    Note over Q: Orders 2 and 3 remain
```

**Reading the output** — Both threads print after their queue operations. The kitchen can print `Consumed : 1` before the kiosk prints `Produced : 1`, even though the kiosk added order 1 first.

**Interview takeaway** — A bounded `BlockingQueue` provides backpressure. When both slots are full, `put()` makes the producer wait until the consumer frees a slot.

### Concurrency Basics — Phase 1J

Run [ThreadPoolDemo](src/lld/concurrency/basics/demo/ThreadPoolDemo.java). The kitchen submits **six orders** as separate `Runnable` tasks. Watch the same **two worker names** appear across multiple orders.

#### Thread pool

`Executors.newFixedThreadPool(2)` runs up to two tasks at once. When both workers are busy, new orders wait in the pool's queue until a worker is free.

```mermaid
flowchart TD
    M["main submits 6 orders"] -->|"execute(task)"| P["Fixed thread pool"]
    P -->|Worker available| W["Worker prepares one order"]
    P -->|Both busy| Q["Queue pending orders"]
    Q -->|Worker becomes free| W
    W -->|Take next queued order| W
```

#### Execution

Here is one possible assignment. Each worker can start its next order as soon as it finishes the previous one. The workers do not need to finish in pairs.

```mermaid
sequenceDiagram
    participant M as Main
    participant E as ExecutorService
    participant A as Worker 1
    participant B as Worker 2
    M->>E: Submit orders 1 through 6
    E->>A: Order 1
    E->>B: Order 2
    M->>E: close() at end of try block
    Note over M: Wait for termination
    A-->>E: Finished 1
    E->>A: Order 3
    B-->>E: Finished 2
    E->>B: Order 4
    A-->>E: Finished 3
    E->>A: Order 5
    B-->>E: Finished 4
    E->>B: Order 6
    A-->>E: Finished 5
    B-->>E: Finished 6
    E-->>M: Pool terminated
    Note over M: Kitchen closed
```

**Interview takeaway** — Phase 1I limited the queue to two waiting orders. Here the limit applies to two active workers. The fixed pool uses an unbounded queue, so pending orders can accumulate if they arrive faster than workers finish them.

### Concurrency Basics — Phase 1K

Run [CallableThreadPoolDemo](src/lld/concurrency/basics/demo/CallableThreadPoolDemo.java). The same **two kitchen workers** prepare **six orders**. Each worker prints when it starts an order and returns a message when it finishes. The main thread prints the returned messages.

#### Callable and Future

Each `Callable<String>` prepares one order. Calling `submit(task)` gives main a `Future<String>` immediately. Calling `get()` waits only if the result is still pending.

```mermaid
flowchart TD
    M["Main submits one Callable per order"] --> E["ExecutorService"]
    E -->|Returns a Future| F["Main saves it in the list"]
    E -->|Schedules the task| W["Worker prepares the order"]
    W -->|Returns a String| R["Result available in the Future"]
    F -->|After all six submissions| G["Main calls get on each Future in order"]
    R --> G
    G --> P["Print the finished message"]
```

#### Execution

In this example, order 2 finishes first. Main is waiting for order 1, so it still prints **order 1 before order 2**. The workers can keep preparing other orders while main waits.

```mermaid
sequenceDiagram
    participant M as Main
    participant E as ExecutorService
    participant A as Worker 1
    participant B as Worker 2
    loop Orders 1 through 6
        M->>E: submit(task)
        E-->>M: Save the returned Future
    end
    Note over A,B: Orders 1 and 2 are in progress
    M->>M: Wait on future1.get()
    B-->>E: Order 2 ready
    E->>B: Start order 3
    A-->>E: Order 1 ready
    M->>M: Print result 1
    M->>M: future2.get() returns immediately
    M->>M: Print result 2
    Note over M: Collect results 3 through 6 in order
    M->>E: Close the pool
    E-->>M: Pool terminated
    Note over M: Kitchen closed
```

**Interview takeaway** — Submit all tasks first, then collect results. Calling `get()` immediately after each submission would make main wait before submitting the next order, leaving the second worker idle.

### Concurrency Basics — Phase 1L

Run [CompletableFutureDemo](src/lld/concurrency/basics/demo/CompletableFutureDemo.java). Two kitchen workers handle **six orders**. Order 2 deliberately throws an `IllegalStateException` to simulate an unavailable oven. The other five orders succeed.

#### CompletableFuture and exception handling

On success, `thenApply()` builds the ready message. When order 2 fails, Java skips `thenApply()` and runs `exceptionally()` to produce a fallback message. Either way, `thenAccept()` prints the notification.

```mermaid
flowchart TD
    A["supplyAsync() prepares an order"] -->|Success| B["thenApply() builds the ready message"]
    A -->|Oven unavailable| C["exceptionally() supplies a fallback"]
    B -->|"Order 1 is ready"| D["thenAccept() prints the notification"]
    C -->|"Order 2 failed. Please reorder."| D
    D --> E["Notification stage completes"]
```

#### Execution

In this run, order 2 printed its failure message before order 1 was ready. Main calls `join()` on each `CompletableFuture<Void>` in submission order, but the callbacks can print in any order.

```mermaid
sequenceDiagram
    participant M as Main
    participant A as Worker 1
    participant B as Worker 2
    participant C as Console
    Note over M,B: Submit six orders and register callbacks
    M->>M: Wait for the first notification
    B->>B: Order 2 fails and exceptionally() returns a fallback
    B->>C: Customer notified: Order 2 failed. Please reorder.
    A->>A: thenApply() builds the ready message
    A->>C: Customer notified: Order 1 is ready
    Note over A,B: Prepare orders 3 through 6 and print notifications
    Note over M: Finish joining all stages and close the pool
    M->>C: Kitchen closed
```

**Interview takeaway** — `exceptionally()` lets the next stage continue with a fallback value. It does not retry the failed order.

### Concurrency Basics — Phase 1M

Run [DeadlockDemo](src/lld/concurrency/basics/demo/DeadlockDemo.java). Two cooks need both the oven and the mixer. Each cook locks a different resource first, then sleeps for two seconds **while holding that lock**.

#### Deadlock

If both cooks acquire their first lock before either requests the second, each waits for the other to release a lock. Both threads stay `BLOCKED`. Use **Stop** in IntelliJ to end the demo if it hangs.

```mermaid
flowchart LR
    A["Cook 1"] -->|Waits for| M["Mixer"]
    M -->|Held by| B["Cook 2"]
    B -->|Waits for| O["Oven"]
    O -->|Held by| A
```

#### Deadlock prevention

To try the fix, change Cook 2 to lock the **oven first, then the mixer**, just like Cook 1. Update its print statements to match. Here is one possible execution after that change.

```mermaid
sequenceDiagram
    participant A as Cook 1
    participant O as Oven
    participant M as Mixer
    participant B as Cook 2
    A->>O: Lock oven
    B->>O: Request oven
    Note over B: Waits without holding the mixer
    A->>M: Lock mixer
    A-->>M: Release mixer
    A-->>O: Release oven
    O-->>B: Oven lock acquired
    B->>M: Lock mixer
    B-->>M: Release mixer
    B-->>O: Release oven
    Note over A,B: Both cooks finish
```

**Interview takeaway** — Consistent lock ordering prevents circular wait. A cook waiting for the oven cannot hold the mixer that the other cook needs.

### Concurrency Basics — Phase 1N

Run [VolatileDemo](src/lld/concurrency/basics/demo/VolatileDemo.java). The manager (main thread) closes the kitchen by setting `kitchenOpen` to `false`. The cook checks this shared flag to decide when to stop.

#### Volatile flag

Without `volatile` or another synchronization mechanism, the cook might keep reading `true`. With `volatile`, the cook sees `false` on its next read after the manager writes it.

```mermaid
flowchart TD
    A["Manager writes kitchenOpen = false"] --> B{"How is the flag shared?"}
    B -->|Plain boolean without synchronization| C["Cook may keep seeing true"]
    B -->|Volatile boolean| D["Cook reads false on the next check"]
    D --> E["Cook exits the loop"]
```

#### Memory visibility in action

The short sleep gives the cook time to start. `Thread.onSpinWait()` hints to the JVM that the cook is spinning. Neither provides visibility. The volatile flag does.

```mermaid
sequenceDiagram
    participant M as Manager
    participant F as Volatile flag
    participant C as Cook
    M->>C: start()
    Note over M: Sleep for 100 ms
    loop While the kitchen is open
        C->>F: Read kitchenOpen
        F-->>C: true
    end
    M->>M: Print Manager closes the kitchen
    M->>F: Write false
    M->>M: Call cook.join()
    C->>F: Read kitchenOpen
    F-->>C: false
    C->>C: Print Cook stopped
    C-->>M: Cook thread terminates
    M->>M: Print Shift ended
```

**Interview takeaway** — Use `volatile` for a shared stop flag. It makes updates visible but cannot make a check and an update atomic. For example, two drivers could both see a free parking spot before either reserves it.

### Concurrency Basics — Phase 1O

Run [ReadWriteLockDemo](src/lld/concurrency/basics/demo/ReadWriteLockDemo.java). Two customers read a menu price while an admin updates it from $10 to $15.

#### ReadWriteLock

Customers can hold the read lock together. The admin needs the write lock to change the price. Both locks belong to the same `ReentrantReadWriteLock`.

```mermaid
flowchart TD
    A["Access the menu price"] --> B{"Read or update?"}
    B -->|Read| C["Customer acquires the read lock"]
    B -->|Update| D["Admin acquires the write lock"]
    C --> E["Other readers can read at the same time"]
    D --> F["Other readers and writers must wait"]
    E --> G["Release the lock in finally"]
    F --> G
```

#### Execution example

In this example, both customers read before the admin updates the price. A customer who reads after the update sees $15. The main thread calls `join()` on all three threads before its final read, so it always sees $15.

```mermaid
sequenceDiagram
    participant C1 as Customer 1
    participant C2 as Customer 2
    participant L as Menu price lock
    participant A as Admin
    participant M as Main
    C1->>L: Acquire read lock
    C2->>L: Acquire read lock
    A->>L: Request write lock
    Note over L,A: Admin waits for both readers
    C1->>C1: Read $10
    C1->>L: Release read lock
    C2->>C2: Read $10
    C2->>L: Release read lock
    L-->>A: Grant write lock
    A->>A: Update price to $15
    A->>L: Release write lock
    Note over M: All three join() calls have returned
    M->>L: Acquire read lock
    M->>M: Read $15
    M->>L: Release read lock
```

**Interview takeaway** — Use `ReadWriteLock` when many threads can safely read shared data together but updates require exclusive access.

### Concurrency Basics — Phase 1P

Run [ConcurrentHashMapDemo](src/lld/concurrency/basics/demo/ConcurrentHashMapDemo.java). Two customers try to reserve parking spot A1. Either customer can win, but only one gets the spot.

#### ConcurrentHashMap

With separate `containsKey()` and `put()` calls, both customers could see A1 as available before either books it. `putIfAbsent("A1", customer)` checks and reserves the spot in one atomic operation.

```mermaid
flowchart TD
    A["Customer tries to book A1"] --> B{"What does putIfAbsent return?"}
    B -->|null| C["A1 was free"]
    C --> D["This customer reserved A1"]
    B -->|Existing customer| E["A1 was already booked"]
    E --> F["Keep the original reservation"]
```

#### Execution example

Here, Customer 1 reserves A1 first. The two customer messages can print in either order. The main thread waits for both threads with `join()` before printing the owner.

```mermaid
sequenceDiagram
    participant C1 as Customer 1
    participant B as Bookings
    participant C2 as Customer 2
    participant M as Main
    Note over B: A1 is available
    C1->>B: putIfAbsent(A1, Customer 1)
    B-->>C1: null
    Note over B: A1 belongs to Customer 1
    C2->>B: putIfAbsent(A1, Customer 2)
    B-->>C2: Customer 1
    Note over M: Both join() calls have returned
    M->>B: get(A1)
    B-->>M: Customer 1
```

#### Four interview points

| Feature | What it means |
|---|---|
| Fine-grained updates | Java 21 uses atomic operations and bucket-level locking so updates to different buckets can proceed concurrently. |
| Generally lock-free reads | A `get()` normally reads a value without acquiring a lock. |
| No null keys or values | A `null` result from `get()` means the key has no mapping. |
| Weakly consistent iteration | Iterators can see some concurrent changes and miss others. They do not throw `ConcurrentModificationException` because of those updates. |

**Interview takeaway** — Use `putIfAbsent()` when only the first reservation should succeed. This protects customers sharing one map in a single JVM. Across servers, enforce uniqueness in a shared store.

### Concurrency Basics — Phase 1Q

Run [CountDownLatchDemo](src/lld/concurrency/basics/demo/CountDownLatchDemo.java). A customer orders a sandwich and a coffee. The kiosk announces pickup only when both items are ready.

#### CountDownLatch

The latch starts at 2 because the order needs two signals. The cook and barista each call `countDown()` once. The main thread calls `await()`, which returns when the count reaches zero.

```mermaid
flowchart TD
    A["Order placed • Count = 2"] --> B["Cook prepares sandwich"]
    A --> C["Barista prepares coffee"]
    B --> D["Cook calls countDown()"]
    C --> E["Barista calls countDown()"]
    D --> F["Both signals received • Count = 0"]
    E --> F
    F --> G["Main thread returns from await()"]
    G --> H["Order ready for pickup"]
```

#### Execution example

The cook finishes first in this example. The coffee could be ready first, but the pickup message always prints last.

```mermaid
sequenceDiagram
    participant M as Main
    participant C as Cook
    participant B as Barista
    participant L as CountDownLatch
    M->>L: Initialize count to 2
    M->>C: start()
    M->>B: start()
    M->>L: await()
    C->>C: Print Sandwich ready
    C->>L: countDown()
    Note over L: Count = 1
    B->>B: Print Coffee ready
    B->>L: countDown()
    Note over L: Count = 0
    L-->>M: await() returns
    M->>M: Print Order ready for pickup
```

**Interview takeaway** — `join()` waits for a thread to finish. `await()` waits for the required number of signals. A latch cannot be reset, so each new order needs its own latch.

### Concurrency Basics — Phase 1R

Run [VirtualThreadDemo](src/lld/concurrency/basics/demo/VirtualThreadDemo.java) with Java 21 or later. The kiosk checks orders 101 and 102 concurrently. Each check prints `Virtual: true` and uses `Thread.sleep(1000)` to simulate a one-second wait for an API response.

#### Virtual threads

`Thread.startVirtualThread()` creates and starts a lightweight thread for each check. The JVM schedules virtual threads on platform threads called carriers. While a virtual thread sleeps, its carrier can run another task.

```mermaid
flowchart TD
    A["Kiosk checks two orders"] --> B["Virtual thread for order 101"]
    A --> C["Virtual thread for order 102"]
    B --> D["JVM scheduler"]
    C --> D
    D --> E["Available carrier threads run the checks"]
    E --> F["A virtual thread sleeps while waiting"]
    F --> G["Its carrier can run other work"]
    G --> H["When the wait ends, an available carrier resumes the check"]
```

#### Execution example

Either order can finish first. The main thread calls `join()` on both virtual threads, so it prints the final message only after both have finished.

```mermaid
sequenceDiagram
    participant M as Main
    participant A as Order 101
    participant B as Order 102
    M->>A: Start virtual thread
    M->>B: Start virtual thread
    par Check order 101
        A->>A: Print virtual thread status
        A->>A: Sleep for one second
        A->>A: Print Order 101 is ready
    and Check order 102
        B->>B: Print virtual thread status
        B->>B: Sleep for one second
        B->>B: Print Order 102 is ready
    end
    Note over M: Both join() calls have returned
    M->>M: Print Both checks finished
```

**Interview takeaway** — Virtual threads can increase throughput when many tasks spend time waiting for I/O. They do not make an individual API call faster.

## HLD Roadmap

Start with the [HLD notes guide](docs/hld/README.md).

### System Fundamentals

- [ ] CPU, RAM, and storage
- [ ] Bits, bytes, and data-size estimation
- [ ] Request/response flow
- [ ] Network latency, bandwidth, and throughput
- [ ] Distributed systems fundamentals
- [ ] Vertical and horizontal scaling

### System Design Framework

- [ ] Clarify scope and assumptions
- [ ] Define functional requirements
- [ ] Define non-functional requirements
- [ ] Estimate traffic, storage, and bandwidth
- [ ] Design APIs and data models
- [ ] Draw the high-level architecture
- [ ] Identify bottlenecks and failure scenarios
- [ ] Explain scaling decisions and tradeoffs

### Databases and Data Distribution

- [ ] SQL vs. NoSQL
- [ ] Schema design and database selection
- [ ] Transactions and ACID properties
- [ ] Consistency and availability
- [ ] Database indexing
- [ ] Replication
- [ ] Range-based and hash-based sharding
- [ ] Shard keys, hot partitions, and resharding
- [ ] Consistent hashing and virtual nodes

### Caching and Redis

- [ ] Caching fundamentals
- [ ] Cache-aside pattern
- [ ] TTL and eviction policies
- [ ] Cache invalidation
- [ ] Redis data structures
- [ ] Distributed caching

### Networking and Traffic Management

- [ ] Load balancing — L4 vs. L7
- [ ] Load-balancing algorithms
- [ ] Health checks and failover
- [ ] Reverse proxies and TLS termination
- [ ] Forward proxies
- [ ] CDN and edge caching
- [ ] Cache hits, misses, and invalidation

### Messaging and Kafka

- [ ] Synchronous vs. asynchronous processing
- [ ] Message queues and publish/subscribe
- [ ] Kafka producers, consumers, and brokers
- [ ] Topics, partitions, and partitioning strategies
- [ ] Consumer groups and offsets
- [ ] Ordering and delivery semantics
- [ ] Replication, leader election, and acknowledgments
- [ ] Retention, retries, and dead-letter topics
- [ ] Fault tolerance and scaling

### Concurrency and Reliability

- [ ] Reservation and temporary-hold workflows
- [ ] Optimistic and pessimistic locking
- [ ] Idempotency and duplicate-event handling
- [ ] Timeouts, retries, and dead-letter queues
- [ ] Provider failover
- [ ] Logging, monitoring, and alerting

### Rate Limiting

- [ ] Fixed window
- [ ] Sliding window
- [ ] Token bucket
- [ ] Leaky bucket
- [ ] Distributed rate limiting with Redis
- [ ] Burst handling, throttling, and retry guidance

## HLD Case Studies

These are learning exercises inspired by common system design problems, not claims about the internal architecture of the named products.

| Case Study | Areas to Explore | Status |
|------------|------------------|--------|
| URL shortener | ID generation, Base62, redirects, caching, expiration, analytics | Planned |
| Booking system | Availability, temporary holds, concurrency, payments, cancellations | Planned |
| Notification system | SMS, email, push, queues, preferences, retries, delivery tracking | Planned |
| WhatsApp-style messaging | WebSockets, groups, presence, ordering, offline messages, encryption | Planned |
| Payment service | Payment lifecycle, idempotency, webhooks, refunds, reconciliation, ledger | Planned |
| Instagram-style platform | Media uploads, feeds, fan-out, CDN, sharding, notifications | Planned |
| Netflix-style streaming | Transcoding, adaptive bitrate, CDN, playback tracking, multi-region design | Planned |
| Ad click aggregator | Event ingestion, Kafka, aggregation, deduplication, stream vs. batch | Planned |
| Leaderboard | Redis sorted sets, score updates, top-N queries, ranking, ties | Planned |
| Google Maps-style service | Geospatial indexing, geocoding, map tiles, routing, ETA, traffic | Planned |
| Google Docs-style editor | Collaboration, WebSockets, OT/CRDT, versioning, offline synchronization | Planned |
| Log aggregator | Collection, parsing, buffering, indexing, retention, search, alerting | Planned |

## Practice Approach

### For LLD

1. Clarify requirements and expected behavior.
2. Identify classes, responsibilities, and relationships.
3. Sketch a class diagram.
4. Implement the design in Java.
5. Test common scenarios and edge cases.
6. Refactor and document design decisions.

### For HLD

1. Define scope and requirements.
2. Estimate traffic and storage needs.
3. Design APIs and data models.
4. Draw the system architecture.
5. Explore bottlenecks, failures, and scaling.
6. Compare alternatives and document tradeoffs.

For each completed exercise, aim to include:

- Requirements and assumptions
- Design diagrams
- Implementation or architecture explanation
- Tests or example scenarios
- Tradeoffs and limitations
- Lessons learned

## Running the Code

Runnable design-pattern examples live in demo subpackages and use the Demo suffix.

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure JDK 25.
4. Open the Java exercise you want to run.
5. Run its `main` method.

HLD notes and architecture diagrams belong under `docs/hld/`.
Java LLD implementations belong under `src/lld/`.
