# Java Bank Account Management System

A console-based banking system built with core Java.

## Features
- Create Savings / Current accounts
- Secure PIN-based login
- Deposit, Withdraw, Transfer money
- Transaction history with timestamps
- Change PIN
- Data persists between runs (file-based storage)
- Minimum balance validation (₹500)

## Project Structure
```
bank-account-system/
├── src/
│   └── com/bank/
│       ├── Main.java              ← Entry point + UI flow
│       ├── model/
│       │   └── Account.java       ← Account data model
│       ├── service/
│       │   └── BankService.java   ← All business logic
│       └── util/
│           └── ConsoleUI.java     ← Console helpers
├── run.bat   ← Run on Windows
└── run.sh    ← Run on Mac/Linux
```

## How to Run

### Windows
```
run.bat
```

### Mac / Linux
```bash
chmod +x run.sh
./run.sh
```

### IntelliJ IDEA
1. Open IntelliJ → Open folder `bank-account-system`
2. Right-click `src` → Mark as Sources Root
3. Run `Main.java`

## Concepts Covered
- OOP: Classes, Encapsulation, Constructors
- Collections: HashMap, ArrayList
- Exception Handling: try/catch/throw
- File I/O: Serialization with ObjectOutputStream
- Java: Scanner, Random, LocalDateTime, String formatting
