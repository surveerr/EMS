# Employee Management System (EMS) — Phase 1

A console-based, menu-driven Employee Management System built in **Core Java**,
implementing the Business Requirement Specification (BRS v1.0) for
TechNova Solutions Pvt. Ltd.

## How to run

Requires a JDK (Java 8+). No external libraries or frameworks are used.

```bash
# From the project root (Linux/macOS)
javac -d bin -encoding UTF-8 $(find src -name "*.java")
java -cp bin com.technova.ems.EMSApplication

# Windows (PowerShell)
Get-ChildItem -Recurse -Filter *.java -Path src | ForEach-Object { $_.FullName } | javac -d bin -encoding UTF-8 -
java -cp bin com.technova.ems.EMSApplication
```

## Default login credentials

At least one valid user is always available on startup (Sec. 5 business rule):

| Username  | Password  |
| --------- | --------- |
| admin     | admin123  |
| hr.exec   | hr@123    |

Login allows a maximum of **3** unsuccessful attempts before the application
closes automatically (FR-003). This limit is a single constant
(`MAX_LOGIN_ATTEMPTS` in `AuthenticationService.java`) and is easy to change.

## Application flow

```
Welcome Screen → Login → Dashboard
                            ├── 1. Employee Management
                            │      ├── Register Employee
                            │      ├── Search Employee (by ID / Name / Email / Mobile)
                            │      ├── View Employee Details
                            │      ├── Update Employee (Email, Mobile, Department, Salary, Status only)
                            │      ├── Remove Employee (with confirmation)
                            │      └── Employee Daily Work
                            ├── 2. Reports
                            │      ├── Status counts (Total/Active/Inactive/Suspended)
                            │      ├── Department-wise counts
                            │      ├── Employee Type-wise counts
                            │      └── Salary report (Highest/Lowest/Average)
                            ├── 3. Logout → back to Login
                            └── 4. Exit Application
```

## Design notes / BRS traceability

| BRS Section | Implementation |
| --- | --- |
| Sec. 3.1 — Allowed stack | `Scanner` for input, plain arrays (`Employee[]`, `User[]`) for storage, `switch`/loops for menus. No Collections, Streams, Lambdas, File I/O, JDBC, or GUI anywhere in the code. |
| FR-001 | `EMSApplication.showWelcomeScreen()` — shows company name, app name, version, then redirects to login. |
| FR-002 / FR-003 / FR-004 | `AuthenticationService` — mandatory credential checks, attempt counter, safe shutdown on lockout, logout back to Login. |
| FR-005–FR-010 | `EmployeeService` — array-based CRUD with system-generated unique IDs (`EMP001`, `EMP002`, …), duplicate checks, capacity checks, immutable ID/Joining Date, category-based daily work. |
| FR-011 | `ReportService` — status/department/type counts and salary statistics, computed live from current array data. |
| Sec. 8 | `MasterData` — predefined Department, Employee Type, Gender, Status, Search-criteria master values; adding new values later only means extending the arrays. |
| Sec. 9 | `ValidationUtil` — name, age, email, mobile, salary, date validation; every input prompt loops until a valid value is given. |
| Sec. 10 | `EmployeeNotFoundException`, `DuplicateEmployeeException`, `StorageFullException`, `InvalidInputException` — custom checked exceptions with user-friendly messages; the app never crashes on bad input, invalid menu choices simply redisplay the menu. |
| Sec. 11 (NFRs) | Modular one-class-per-responsibility design (`Employee`, `User`, `MasterData`, `AuthenticationService`, `EmployeeService`, `ReportService`, `EMSApplication`) so later phases (Collections, File I/O, JDBC, Spring Boot) can be layered in without a rewrite. |

## File structure

Classes are grouped into sub-packages by responsibility for readability:

```
src/com/technova/ems/
├── EMSApplication.java              (main class — welcome screen, dashboard, menus)
│
├── model/                            com.technova.ems.model
│   ├── Employee.java                 (employee entity)
│   └── User.java                     (login account entity)
│
├── service/                          com.technova.ems.service
│   ├── AuthenticationService.java    (login / logout / attempt limit)
│   ├── EmployeeService.java          (array-based employee CRUD)
│   └── ReportService.java            (reporting/statistics)
│
├── util/                             com.technova.ems.util
│   ├── MasterData.java               (department/type/gender/status masters)
│   └── ValidationUtil.java           (field validation rules)
│
└── exception/                        com.technova.ems.exception
    ├── EmployeeNotFoundException.java
    ├── DuplicateEmployeeException.java
    ├── StorageFullException.java
    └── InvalidInputException.java
```

**Dependency direction:** `EMSApplication` → `service` → `model` / `util` / `exception`.
`model` depends only on `util` (for master-data lookups when formatting output).
No cyclic package dependencies exist.

Employee data is held in memory only, for the duration of program execution,
per Sec. 12.1 (Assumptions) — this matches the Phase 1 scope (no persistent
storage).
