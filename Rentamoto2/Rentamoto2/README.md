# 🚴 RENTAMOTO - Bike Rental Management System

A comprehensive **Java Swing** desktop application for managing bike rentals with in-memory data storage. This application provides a complete GUI solution for bike rental businesses with user management, inventory tracking, rental processing, and analytics.

---

## 📋 Table of Contents

- [Features](#features)
- [System Requirements](#system-requirements)
- [Installation & Setup](#installation--setup)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Usage Guide](#usage-guide)
- [Default Credentials](#default-credentials)
- [Screenshots](#screenshots)
- [Technologies Used](#technologies-used)
- [Troubleshooting](#troubleshooting)

---

## ✨ Features

### 🔐 User Management
- **User Registration** - Create new user accounts with validation
- **Secure Login** - Username/password authentication
- **Role-based Access** - Admin and regular user roles
- **Profile Management** - Update user information

### 🚲 Bike Inventory Management (Admin)
- **Add Bikes** - Add new bikes to inventory
- **Edit Bikes** - Update bike details, rates, and maintenance status
- **Delete Bikes** - Remove bikes from inventory
- **Track Availability** - Real-time bike availability status
- **Maintenance Tracking** - Monitor bike condition

### 🎫 Rental Process
- **Browse Available Bikes** - View all bikes with details
- **Rent Bikes** - Select bike and duration with automatic cost calculation
- **Return Bikes** - Complete rentals and free up bikes
- **Rental History** - Track active and past rentals

### 📊 Reporting & Analytics (Admin)
- **Total Rentals** - Count of all completed rentals
- **Revenue Tracking** - Total earnings from rentals
- **Bike Popularity** - Ranking of most rented bikes
- **Real-time Statistics** - Live dashboard updates

### 🎨 Modern UI Features
- **Gradient Backgrounds** - Beautiful color schemes
- **Responsive Tables** - JTable with custom styling
- **Interactive Forms** - Input validation and error handling
- **Card Layout Navigation** - Smooth panel switching
- **Custom Icons** - Emoji-based visual indicators
- **In-Memory Storage** - Fast data access without database setup

---

## 💻 System Requirements

- **Java Development Kit (JDK)** - Version 8 or higher
- **Operating System** - Windows, macOS, or Linux
- **RAM** - Minimum 2GB recommended
- **Screen Resolution** - 1024x768 or higher

---

## 🛠️ Installation & Setup

### Step 1: Install Prerequisites

1. **Install Java JDK**
   - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
   - Set JAVA_HOME environment variable
   - Verify installation: `java -version`

### Step 2: Compile and Run

#### Option A: Using Command Line

1. **Navigate to project directory:**
   ```bash
   cd "c:\Users\Hitesh\OneDrive\Desktop\New folder\Rentamoto2"
   ```

2. **Compile all Java files:**
   ```bash
   javac -d bin -sourcepath src src/Main.java
   ```

3. **Run the application:**
   ```bash
   java -cp bin Main
   ```

#### Option B: Using an IDE (Eclipse/IntelliJ/NetBeans)

1. **Import the project** into your IDE
2. **Run** `Main.java`

---

## 📁 Project Structure

```
Rentamoto2/
│
├── src/
│   ├── Main.java                    # Application entry point
│   │
│   ├── db/
│   │   └── DBConnection.java        # Database connection handler
│   │
│   ├── models/
│   │   ├── User.java                # User entity class
│   │   ├── Bike.java                # Bike entity class
│   │   └── Rental.java              # Rental entity class
│   │
│   ├── services/
│   │   ├── UserService.java         # User CRUD operations
│   │   ├── BikeService.java         # Bike CRUD operations
│   │   └── RentalService.java       # Rental CRUD operations
│   │
│   └── ui/
│       ├── LoginFrame.java          # Login screen
│       ├── RegisterFrame.java       # Registration screen
│       ├── Dashboard.java           # Main dashboard
│       ├── BikeListPanel.java       # View all bikes
│       ├── BikeManagementPanel.java # Admin bike management
│       ├── RentBikePanel.java       # Rent bike interface
│       ├── ReturnBikePanel.java     # Return bike interface
│       └── ReportsPanel.java        # Analytics dashboard
│
└── database.sql                     # Database schema and sample data
```

---

## 🚀 How to Run

1. **Ensure MySQL server is running**
2. **Database 'rentamoto' is created** (run `database.sql`)
3. **Update database credentials** in `DBConnection.java`
4. **Add MySQL Connector JAR** to classpath
5. **Compile and run** `Main.java`

The application will:
- Test database connection
- Display connection status in console
├── src/                        # Source code directory
│   ├── Main.java               # Application entry point
│   ├── models/                 # Data model classes
│   │   ├── Bike.java           # Bike entity
│   │   ├── User.java           # User entity
│   │   └── Rental.java         # Rental transaction entity
│   ├── services/               # Business logic layer (in-memory)
│   │   ├── BikeService.java    # Bike CRUD operations
│   │   ├── UserService.java    # User authentication & management
│   │   └── RentalService.java  # Rental transaction handling
│   ├── ui/                     # User interface components
│   │   ├── LoginFrame.java     # Login window
│   │   ├── RegisterFrame.java  # Registration window
│   │   ├── Dashboard.java      # Main application window
│   │   ├── BikeListPanel.java  # View all bikes
│   │   ├── BikeManagementPanel.java # Admin bike CRUD
│   │   ├── RentBikePanel.java  # Rental creation form
│   │   ├── ReturnBikePanel.java # Return processing
│   │   └── ReportsPanel.java   # Analytics dashboard
│   └── utils/                  # Utility classes
│       └── UIHelper.java       # UI styling helpers
├── bin/                        # Compiled .class files
└── README.md                   # This file

---

## 📖 Usage Guide

### For Regular Users

1. **Register/Login**
   - Create account or login with credentials
   - After login, access the dashboard

2. **Browse Bikes**
   - Click "View Bikes" to see all available bikes
   - View bike details, rates, and availability

3. **Rent a Bike**
   - Click "Rent a Bike"
   - Select bike from dropdown
   - Choose rental hours (1-24)
   - Confirm rental (cost calculated automatically)

4. **Return a Bike**
   - Click "Return Bike"
   - Select active rental from table
   - Confirm return

### For Admin Users

All user features plus:

5. **Manage Bikes**
   - Click "Manage Bikes"
   - **Add**: Enter bike details and save
   - **Edit**: Select bike, modify details
   - **Delete**: Select bike and remove

6. **View Reports**
   - Click "Reports"
   - View total rentals and revenue
   - Check bike popularity rankings
   - Refresh data anytime

---

## 🔑 Default Credentials

### Admin Account
- **Username:** `admin`
- **Password:** `admin123`
- **Access:** Full system access including reports and bike management

### Sample User Accounts
- **Username:** `user1` | **Password:** `pass123`
- **Username:** `user2` | **Password:** `pass123`

**Note:** All data is stored in memory and will be reset when the application restarts.

---

## 🖼️ Screenshots

### Login Screen
- Modern gradient background
- Clean authentication form
- Registration option

### Dashboard
- Menu-based navigation
- Welcome screen with feature cards
- Role-based menu items

### Bike List
- JTable with bike details
- Color-coded availability
- Refresh functionality

### Rental Panel
- Dropdown bike selection
- Hour spinner (1-24 hours)
- Real-time cost calculation

### Admin Reports
- Statistics cards
- Bike popularity table
- Revenue tracking

---

## 🛠️ Technologies Used

- **Java SE 8+** - Core programming language
- **Java Swing** - GUI framework
- **In-Memory Data Storage** - ArrayList-based data management
- **OOP Principles** - Encapsulation, inheritance, modularity
- **MVC Pattern** - Model-View separation

---

## 🔧 Troubleshooting

### Compilation Errors

**Problem:** Cannot find symbol errors

**Solutions:**
1. Ensure all source files are in correct packages
2. Compile from root directory
3. Use correct package structure
4. Check Java version compatibility

### UI Not Displaying Correctly

**Problem:** Buttons or text appear cut off

**Solutions:**
1. Update Java to latest version
2. Try different Look and Feel in `Main.java`
3. Increase screen resolution
4. Check DPI scaling settings

### Data Not Persisting

**Problem:** All data disappears when application closes

**Explanation:**
- This is expected behavior - data is stored in memory only
- All data resets to default values on restart
- To persist data, you would need to implement file-based or database storage
2. Check sample data was inserted
3. Refresh table using refresh button
4. Check database connection

---

## 📝 Additional Notes

### Security Considerations
- Passwords are stored in **plain text** (for demonstration)
- In production, use **password hashing** (BCrypt, SHA-256)
- Implement **SQL injection prevention** with PreparedStatements (already done)

### Future Enhancements
- Password encryption
- Email notifications
- Payment gateway integration
- Booking system with date/time
- User profile pictures
- Advanced search and filters
- Export reports to PDF/Excel
- Mobile app integration

### Code Quality
- **Modular design** - Separated concerns (MVC-like)
- **Reusable components** - Service classes for CRUD
- **Exception handling** - Try-catch blocks throughout
- **Input validation** - Form validation and error messages
- **Documentation** - JavaDoc comments for classes/methods

---

## 👨‍💻 Development

### Adding New Features

1. **New Model:** Create in `models/` package
2. **Database Operations:** Create service in `services/`
3. **UI Component:** Create panel in `ui/`
4. **Integration:** Add to Dashboard menu

### Modifying Database

1. Update `database.sql`
2. Modify corresponding model class
3. Update service methods
4. Refresh UI components

---

## 📄 License

This project is created for educational purposes. Free to use and modify.

---

## 🤝 Support

For issues or questions:
1. Check troubleshooting section
2. Review code comments
3. Verify database setup
4. Check console output for errors

---

## ✅ Checklist Before Running

- [ ] Java JDK installed and configured
- [ ] MySQL Server installed and running
- [ ] MySQL Connector/J JAR downloaded
- [ ] Database created using `database.sql`
- [ ] Database credentials updated in `DBConnection.java`
- [ ] MySQL Connector JAR added to classpath
- [ ] All Java files compiled without errors
- [ ] Application runs and shows login screen

---

**Happy Renting! 🚴‍♂️🚴‍♀️**

---

*RENTAMOTO - Making Bike Rentals Simple and Efficient*
