# Employee Management & Payroll Processing System

A complete console-based Core Java 17 project built from the supplied PRD. It uses only the Java standard library and keeps all data in memory.

## Open in IntelliJ IDEA
1. Extract the ZIP.
2. In IntelliJ IDEA choose **File → Open** and select the extracted `EmployeeManagementPayrollSystem` folder (the one containing `pom.xml`).
3. Allow IntelliJ to import the Maven project and set the Project SDK to Java 17 or newer.
4. Run `src/main/java/com/corejava/employeepayroll/main/EmployeeManagementApplication.java`, or run `mvn clean compile exec:java` from the project directory.

## Features
- Employee CRUD, activation/deactivation, ID/name search, filtering and skills (`ArrayList`, `HashMap`, `HashSet`).
- Department CRUD and employee assignment/grouping.
- Permanent, contract and intern salary calculations through an abstract employee hierarchy.
- FIFO payroll request queue (`ArrayDeque`), payroll history and status tracking.
- Reports by department, designation, status and salary range; highest/lowest paid employee.
- Bulk payroll using `ExecutorService`, `Callable`, `Future`, `ConcurrentHashMap`, `AtomicInteger` and synchronization.
- Input validation and custom exceptions.

## Notes
- Data is intentionally in-memory only, as required by the PRD. Restarting the application clears it.
- A few sample departments and employees are loaded at startup so the reports and payroll features can be tried immediately.
- Payroll amounts are illustrative gross/net calculations, not statutory tax or compliance advice.
