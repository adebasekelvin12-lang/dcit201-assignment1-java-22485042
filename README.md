# DCIT 201 – Assignment 1: Object-Oriented Programming in Java

* **Full Name:** Adebase Kelvin Awinsongya
* **Student ID:** 22485042
* **Public GitHub Repository:** https://github.com

---

## How to Compile and Run Each Question

Each question folder is standalone with no `package` statements. From the root of the repository, open a terminal and run:

### Question 1: Encapsulation (`q1-encapsulation`)
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance (`q2-inheritance`)
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism (`q3-polymorphism`)
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction (`q4-abstraction`)
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Program Outputs

### Question 1 Output (`WalletTest`)
```text
Valid deposit (6000): true
Invalid deposit (-50): false
Withdraw with wrong PIN: false
Successful withdrawal (1500): true
Transfer to Kwame (1000): true
Withdraw larger than balance (2000): false
Withdraw breaking daily limit (3000): false
Change PIN (wrong old PIN): false
Change PIN (valid): true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

--- Final Wallet States ---
Ama Mensah (024****567): GHS 3500.00 | Transactions: 3
Kwame Boateng (055****543): GHS 1000.00 | Transactions: 1
```

### Question 2 Output (`VehicleTest`)
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00

Reg: GN-3456-24 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 150.00
```

### Question 3 Output (`PayrollTest`)
```text
--- Staff Payroll ---
[STF-001] Dr. Kwabena Osei (Salaried) - Pay: GHS 6500.00
[STF-002] Abena Mensah (Hourly) - Pay: GHS 4450.00
[STF-003] Yaw Boateng (Commission) - Pay: GHS 4400.00
[INT-004] Efua Darko (Intern) - Pay: GHS 1200.00

Total Payroll: GHS 16550.00

Default Bonus (10%) for Yaw Boateng: GHS 440.00
Custom Bonus (15%) for Yaw Boateng: GHS 660.00

--- Staff Descriptions ---
Dr. Kwabena Osei is on a fixed amount.
Abena Mensah worked 172.0 hours.
Yaw Boateng made GHS 30000.00 in sales.
Efua Darko is on a fixed amount.
```

### Question 4 Output (`NotificationTest`)
```text
--- Sending All Notifications ---
[SMS] To: 0241234567 | Message: Lecture moved to Room N1 at 10... | Cost: GHS 0.05
[SMS] To: 0559876543 | Message: Reminder: DCIT 201 Object-Orie... | Cost: GHS 0.10
[Email] To: student@st.ug.edu.gh | Message: Your semester registration has... | Cost: GHS 0.00
[Push] To: tok_ug_student_98765 | Message: New grade posted for DCIT 201. | Cost: GHS 0.00
[Email] Failed: Invalid recipient (invalid-email.com)

Total Cost of Valid Notifications: GHS 0.15

--- Scheduling Valid Schedulable Notifications ---
Scheduled SMS to 0241234567 for 2026-12-28 08:00
Scheduled SMS to 0559876543 for 2026-12-28 08:00
Scheduled Email to student@st.ug.edu.gh for 2026-12-28 08:00
```

---

## Conceptual Answers ("In your README")

### Question 1: Encapsulation
* **Why `MoMoWallet` has no `setBalance()` and no `getPin()`:**
  * Omitting `setBalance()` ensures the balance can only change through `deposit()`, `withdraw()`, and `transfer()`, which enforce business rules (positive amounts, sufficient balance, valid PIN, and the GHS 5,000 daily withdrawal limit) and accurately track `transactionCount` and `withdrawnToday`.
  * Omitting `getPin()` prevents external classes from reading the user's secret PIN; external code can only verify or update the PIN through `withdraw()`, `transfer()`, or `changePin()`.
* **What could go wrong if `balance` were `public`:**
  * Any external code could directly assign invalid values (such as a negative balance like `wallet.balance = -500`), grant free money (`wallet.balance = 1000000`), bypass the daily withdrawal limit, or modify funds without incrementing `transactionCount`.

### Question 2: Inheritance
* **Class Hierarchy Diagram:**
  ```text
               Vehicle
             /    |    \
            /     |     \
        Trotro   Taxi   IntercityBus
                             |
                           VipBus
  ```
* **Compiler Error When Trying to Override `getRegistrationNumber()` in `Taxi`:**
  ```text
  Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
      public String getRegistrationNumber() {
                    ^
    overridden method is final
  1 error
  ```
* **Explanation:** In `Vehicle`, `getRegistrationNumber()` is declared with the `final` keyword (`public final String getRegistrationNumber()`). In Java, a `final` method cannot be overridden by any subclass, guaranteeing that a vehicle's registration number behavior remains unchanged across all subclasses.

### Question 3: Polymorphism
* **Compile-time Polymorphism (Static Binding):**
  * Demonstrated in `Payroll` through **method overloading**: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. Both methods share the same name (`calculateBonus`), and the Java compiler determines which version to invoke at compile time based on the number and types of arguments passed.
* **Run-time Polymorphism (Dynamic Dispatch):**
  * Demonstrated through **method overriding** of `calculatePay()` and `getRole()` across `Employee`, `HourlyEmployee`, `CommissionEmployee`, and `Intern`, as well as inside `Employee.toString()` and `Payroll.totalPayroll(Employee[] staff)`.
* **Why each employee prints the correct role even though the array type is `Employee[]`:**
  * Even though the reference type of each element in `staff` is `Employee`, Java uses dynamic method dispatch at run time to look up the actual object's class in memory (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`) and execute that specific subclass's overridden `getRole()` and `calculatePay()` methods inside `toString()`.

### Question 4: Abstraction
* **Compiler Error When Trying `new Notification(...)` in `main`:**
  ```text
  NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
          Notification n = new Notification("0241234567", "Hello");
                           ^
  1 error
  ```
* **Explanation:** `Notification` is declared `abstract` and contains abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`) with no method bodies. Because an abstract class is an incomplete blueprint, Java forbids creating objects directly from it using `new`.
* **Why `Notification` is an `abstract class` while `Schedulable` is an `interface`:**
  * `Notification` represents an **"is-a"** relationship with shared state (`private final String recipient` and `message`), a constructor, getters, and shared template behavior (`public final String send()`) inherited by all notification types.
  * `Schedulable` represents an optional capability (**"can-do"** behavior: `schedule(String dateTime)`) that applies to `SmsNotification` and `EmailNotification`, but not `PushNotification`. Using an interface allows classes to opt into scheduling without forcing every `Notification` subclass to implement it.

---

## AI Tool Usage Statement
* **AI Tool Used:** Google Gemini
* **How It Was Used:** Used as a learning and debugging assistant to clarify assignment requirements, structure the four OOP class designs, verify edge-case validation rules (such as regex patterns for Ghanaian phone numbers and daily withdrawal limits), troubleshoot VS Code terminal/JDK path configuration, and review formatting for the `README.md` documentation. Every line of code was reviewed, compiled, and tested locally before committing.