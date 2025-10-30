# TrainGate - Gym Membership and Transaction Processing System

**Student:** Kurt Ezekiel F. Flores  
**Course:** CIT 508-IT21S3 - Object-Oriented Programming  
**Institution:** Technological Institute of the Philippines, Manila

## Project Overview

TrainGate is a Java Swing-based desktop application for managing gym memberships and transactions. The system provides separate interfaces for administrators and gym members to manage operations efficiently.

## Features

### Admin Features
- Login with admin credentials (username: `admin`, password: `admin123`)
- View all registered members in a table
- Register new members with automatic ID generation
- Process membership renewals
- View all transactions with full details
- Real-time revenue and member count statistics

### Member Features
- Login with member credentials
- View personal profile information
- Check membership status and expiry date
- View complete transaction history
- Track all payments and renewals

## OOP Concepts Demonstrated

1. **Encapsulation** - All classes use private fields with public getters/setters
2. **Inheritance** - `Member` and `Admin` classes extend `User` base class
3. **Polymorphism** - Method overriding in `getUserType()` method
4. **Abstraction** - Clear separation of concerns across packages
5. **File Handling** - Java I/O streams for data persistence
6. **Exception Handling** - Try-catch blocks for robust error management

## Data Structures Used

- **HashMap<String, Member>** - Provides O(1) member lookup by ID
- **ArrayList<Transaction>** - Dynamic list for transaction records
- **Efficient data management** - Fast searches and updates

## Project Structure

```
TrainGate/
├── src/
│   └── traingate/
│       ├── models/          # Data model classes
│       │   ├── User.java
│       │   ├── Member.java
│       │   ├── Admin.java
│       │   ├── Transaction.java
│       │   └── MembershipType.java
│       ├── gui/             # Swing GUI classes
│       │   ├── LoginFrame.java
│       │   ├── RegisterMemberFrame.java
│       │   ├── AdminDashboard.java
│       │   └── MemberDashboard.java
│       ├── utils/           # Utility classes
│       │   ├── DataManager.java
│       │   └── FileHandler.java
│       └── main/            # Main application
│           └── TrainGateApp.java
├── bin/                     # Compiled class files
├── data/                    # Data storage
│   ├── members.txt
│   └── transactions.txt
├── compile.sh               # Compilation script
└── run.sh                   # Run script
```

## How to Compile and Run

### Method 1: Using Scripts
```bash
# Make scripts executable
chmod +x compile.sh run.sh

# Compile the project
./compile.sh

# Run the application
./run.sh
```

### Method 2: Manual Commands
```bash
# Compile
mkdir -p bin
find src -name "*.java" > sources.txt
javac -d bin @sources.txt

# Run
java -cp bin traingate.main.TrainGateApp
```

### Method 3: Using Eclipse IDE
1. Create a new Java Project named "TrainGate"
2. Copy all files from `src/` into the project's `src/` folder
3. Right-click on the project → Build Project
4. Right-click on `TrainGateApp.java` → Run As → Java Application

## Default Credentials

### Admin Login
- **Username:** admin
- **Password:** admin123

### Testing Member Login
1. First, register a new member using the "Register New Member" button
2. Use the created credentials to login as a member

## Membership Types and Pricing

| Type | Duration | Price |
|------|----------|-------|
| Monthly | 30 days | ₱1,500 |
| Quarterly | 90 days | ₱4,000 |
| Yearly | 365 days | ₱15,000 |

## Key Features Explanation

### HashMap Usage
- Members are stored in `HashMap<String, Member>` with Member ID as key
- Provides constant time O(1) lookup for fast member retrieval
- Essential for real-time GUI responsiveness

### ArrayList Usage
- Transactions stored in `ArrayList<Transaction>`
- Allows dynamic growth as new transactions are added
- Maintains insertion order for chronological records

### File I/O
- Data persists between application sessions
- `members.txt` stores all member information
- `transactions.txt` stores all transaction records
- Uses `BufferedWriter` and `BufferedReader` for efficient I/O

### Exception Handling
- All user inputs are validated
- File I/O operations wrapped in try-catch blocks
- Graceful error messages displayed to users

## Testing the Application

### Test Case 1: Register New Member
1. Click "Register New Member" on login screen
2. Fill in all fields (name, username, password, contact, membership type)
3. Click "Register & Pay"
4. Verify success message with Member ID
5. Check that data persists in `data/members.txt`

### Test Case 2: Admin Login and Dashboard
1. Login with admin credentials
2. Verify member count and revenue statistics
3. View members table with all registered members
4. View transactions table with all payment records

### Test Case 3: Member Login and Dashboard
1. Login with member credentials
2. Verify profile information displays correctly
3. Check membership status (Active/Expired)
4. View personal transaction history

### Test Case 4: Membership Renewal
1. Login as admin
2. Select a member from the table
3. Click "Renew Membership"
4. Choose new membership type
5. Verify renewal transaction is created

## Technical Highlights

- **GUI Framework:** Java Swing with custom styling
- **Design Pattern:** Singleton pattern for DataManager
- **Data Validation:** Comprehensive input validation
- **User Experience:** Clean, modern interface with color-coded status
- **Error Handling:** User-friendly error messages
- **Code Organization:** Package-based structure for maintainability

## Learning Outcomes

This project demonstrates:
- Practical application of OOP principles in Java
- GUI development using Swing components
- Data structure selection and implementation
- File handling and data persistence
- Exception handling and input validation
- Event-driven programming
- MVC-like architecture (Models, Views, Controllers)

## Future Enhancements (Optional)

- Check-in/Check-out tracking for gym attendance
- Member search functionality
- Export reports to PDF or CSV
- Email notifications for expiring memberships
- Database integration (MySQL/PostgreSQL)
- User profile pictures
- Barcode/QR code generation for member cards

---

**Developed as a final project for Object-Oriented Programming course**  
**© 2025 Kurt Ezekiel F. Flores**
