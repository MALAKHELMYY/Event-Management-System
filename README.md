# Event Management System (Scenario B: Campus Event Management)

**Course:** CSE336s Software Design Patterns, Fall 2026
**Project:** Smart Campus Services

## Team

| | |
|---|---|
| **Assigned scenario** | B: Campus Event Management |
| **Java version** | 25 (Java SE 25.0.1 LTS) |
| **IDE** | NetBeans |

| # | Member | Student ID |
|---|---|---|
| 1 | Marwa Mohamed Hassan | 2301138 |
| 2 | Mennatallah Abdelrahman | 2300924 |
| 3 | Malak Mostafa Helmy | 2300713 |
| 4 | Giovanni Boulis | 2300063 |
| 5 | Adham Khaled | 2300191 |

## Member contributions

| Group | Member | Classes | Pattern |
|---|---|---|---|
| 1. Core model | Marwa Mohamed Hassan | `Participant`, `Registration`, `Event`, `EventCatalog` | Model (MVC) |
| 2. States | Mennatallah Abdelrahman | `EventState`, `OpenState`, `FullState`, `CancelledState` | State |
| 3. Policies and Observers | Malak Mostafa Helmy | `RegistrationPolicy`, `StudentPolicy`, `StaffPolicy`, `EventObserver`, `ParticipantNotifier`, `AuditLogger` | Strategy, Observer |
| 4. Waitlist | Giovanni Boulis | `Waitlist`, `PriorityWaitlistIterator` | Iterator |
| 5. Commands, Controller, View, Main | Adham Khaled | `Command`, `RegisterCommand`, `CancelCommand`, `CommandHistory`, `EventController`, `ConsoleView`, `Main` | Command, MVC |

## What the system does

A console application that manages campus events: creating events with limited
capacity, registering and cancelling participants, handling full events with a
priority waiting list, and notifying interested components when registrations change.
Data is kept in memory. No database or network is used.

## Design patterns used

| Pattern | Design problem it solves | Main classes |
|---|---|---|
| **MVC** | Keeps the console UI separate from the business logic | Model: `Event`, `Participant`, `Registration`, `EventCatalog`. View: `ConsoleView`. Controller: `EventController` |
| **Strategy** | Staff and students follow different registration rules | `RegistrationPolicy`, `StudentPolicy`, `StaffPolicy` |
| **Observer** | Independent reactions when registrations change | `Event` (subject), `EventObserver`, `ParticipantNotifier`, `AuditLogger` |
| **State** | An event behaves differently when open, full, or cancelled | `Event` (context), `EventState`, `OpenState`, `FullState`, `CancelledState` |
| **Command** | Register and cancel are objects that can be undone | `Command`, `RegisterCommand`, `CancelCommand`, `CommandHistory` |
| **Iterator** | Go through the waiting list in priority order without exposing its storage | `Waitlist`, `PriorityWaitlistIterator` |

## Project structure

```
EventManagementSystem/src/eventmanagement/
  Main.java
  model/        Participant, Registration, Event, EventCatalog
  state/        EventState, OpenState, FullState, CancelledState
  strategy/     RegistrationPolicy, StudentPolicy, StaffPolicy
  observer/     EventObserver, ParticipantNotifier, AuditLogger
  iterator/     Waitlist, PriorityWaitlistIterator
  command/      Command, RegisterCommand, CancelCommand, CommandHistory
  controller/   EventController
  view/         ConsoleView
```

## How to run

**In NetBeans**
1. Clone the repository: `git clone https://github.com/MALAKHELMYY/Event-Management-System.git`
2. Open the `EventManagementSystem` folder as a project (File, Open Project).
3. Right-click `Main.java` and choose **Run File** (or press `Shift+F6`).

**From the command line (PowerShell, from the repository root)**
```
cd EventManagementSystem
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out eventmanagement.Main
```

## Demonstration sequence

The demo runs automatically from `Main` when the program starts, and then the
interactive menu opens. Event E1 has 2 seats and event E2 has 1 seat.
Participants: P1 Ahmed (student), P2 Sara (student), P3 Mona (student), P4 Dr. Khaled (staff).
`ParticipantNotifier` and `AuditLogger` are attached to both events.

| Step | Action | Result printed | Pattern shown |
|---|---|---|---|
| 1 | Ahmed registers for E1 | Registered, Ahmed is notified | Command, State (Open), Observer |
| 2 | Sara registers for E1 (last free seat) | Registered, E1 is announced as **FULL** | State (Open to Full), Observer |
| 3 | Mona registers for E1 | Added to the **waiting list** (event is full) | State (Full) |
| 4 | Dr. Khaled (staff) registers for E1 | Added to the waiting list | State (Full), Strategy (`StaffPolicy`) |
| 5 | Ahmed registers for E1 again | `[ERROR]` already registered | Invalid case: duplicate |
| 6 | View the E1 waiting list | Dr. Khaled is listed **before** Mona although he joined later | Iterator (`PriorityWaitlistIterator`), Strategy (priority) |
| 7 | Ahmed cancels his registration | Seat freed, Dr. Khaled **promoted** from the waiting list | State (Full), Iterator, Observer |
| 8 | View all events | E1 is Full with 2/2 seats and 1 person waiting | MVC |
| 9 | Undo the last action | Ahmed is put back on the waiting list (his seat now belongs to the promoted person) | Command (`undoLast`) |
| 10 | Ahmed cancels for E2 | `[ERROR]` not registered | Invalid case: cancel without registration |
| 11 | Cancel event E2 | E2 becomes **Cancelled** | State (Cancelled), Observer |
| 12 | Dr. Khaled registers for E2 | `[ERROR]` event has been cancelled | State (Cancelled rejects requests) |
| 13 | Print the audit log | Every change in order | Observer (`AuditLogger`) |

## Known limitations

- Data is stored in memory only and is lost when the program ends.
- **Undo after a waiting-list promotion:** undoing a cancellation re-registers the person, but if their seat was already given to someone from the waiting list, they re-enter the waiting list instead of getting the seat back.
