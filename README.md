# Logistics Management System

An enterprise Java application designed to improve logistics management through real-time cargo tracking, route optimization, dynamic transaction management, and robust security measures.

## 🚀 Features

- **Real-time Cargo Tracking**: Live tracking of shipment location and status with stakeholder visibility
- **Route Optimization**: Dynamic route adjustment using interceptor classes with real-time data integration
- **Automated Notifications**: Time-based email notifications for shipment updates every 30 minutes
- **Dynamic Transaction Management**: ACID-compliant transaction handling using JTA
- **Security Architecture**: Role-based access control with data encryption and audit logging
- **Modular Design**: Organized component structure for improved maintainability

## 🏗️ Architecture

The application follows a modular enterprise architecture with the following key components:

- **Authentication Module**: File Realm-based authentication and authorization
- **Logistics Data Module**: Core business logic for cargo and shipment management  
- **Web Module**: User interface and web services
- **Time Services**: Scheduled notification system using annotations

## 🛠️ Technology Stack

- **Java Enterprise Edition (Java EE)**
- **Enterprise JavaBeans (EJB)** - Business logic implementation
- **Java Transaction API (JTA)** - Transaction management
- **Timer Service** - Automated email scheduling
- **Interceptor Classes** - Cross-cutting concerns (logging, security, route optimization)
- **JUnit** - Testing framework

## 📋 Prerequisites

- Java Development Kit (JDK) 8 or higher
- Java EE application server (e.g., GlassFish, WildFly, WebLogic)
- Database server (configuration depends on your setup)
- Email server configuration for notification services

## 🚀 Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/uchithvihanga/logistics-management-system.git
   cd logistics-management-system
   ```

2. **Configure Database**
   - Set up your database connection in the application server
   - Update database configuration files as needed

3. **Configure Email Service**
   - Update email server settings for automated notifications
   - Configure SMTP settings in your application server

4. **Deploy Application**
   - Build the project using your preferred build tool
   - Deploy the EAR/WAR file to your Java EE application server

5. **Set up Security Realm**
   - Configure File Realm for authentication in your application server
   - Set up user roles and permissions

## 🔐 Security Features

- **Data Encryption**: Sensitive data including passwords are encrypted
- **Role-Based Access Control**: User permissions based on defined roles
- **Authentication & Authorization**: File Realm implementation
- **Audit Logging**: Comprehensive tracking of data access and modifications
- **Unauthorized Access Protection**: EJB-level security enforcement

## 🧪 Testing

The project uses JUnit for comprehensive testing coverage:

### Test Scenarios

1. **Unauthorized Access Verification**
   - **Objective**: Ensure unauthorized access to EJB components is blocked
   - **Coverage**: Service bean security validation

2. **Email Notification Testing**
   - **Objective**: Verify shipment update email functionality
   - **Coverage**: Automated notification system validation

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=YourTestClass
```

## 🏛️ Key Design Patterns

- **Interceptor Pattern**: For cross-cutting concerns like logging and route optimization
- **Transaction Demarcation**: Bean-managed and container-managed transactions
- **Service Layer Pattern**: Separation of business logic using EJB
- **Timer Service Pattern**: Scheduled tasks for automated notifications

## 📊 Benefits of EJB Technology

- **Simplified Development**: Standardized business logic implementation
- **Scalability**: Container-managed resource pooling and caching
- **Performance**: Optimized concurrency handling
- **Security Integration**: Seamless Java EE security mechanism integration
- **Code Reusability**: Modular component design for maintainability

## 🔄 Transaction Management

The system implements dynamic transaction management with:
- ACID property compliance
- Bean-managed transactions for complex scenarios
- Container-managed transactions for standard operations
- Automatic rollback on transaction failures

## 📱 Real-time Features

- Live cargo location tracking
- Dynamic route adjustment based on:
  - Traffic conditions
  - Weather updates
  - Real-time logistics data
- Automated stakeholder notifications


## 👨‍💻 Author

**Uchith Vihanga**

---

*This logistics management system leverages enterprise Java technologies to provide a robust, scalable, and secure solution for modern supply chain management needs.*
