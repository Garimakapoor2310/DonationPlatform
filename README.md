# Donation Platform

A Java web-based donation management system built using **JSP, Servlets, JDBC, and MySQL**.  
The project follows the **MVC architecture** and supports **user and admin roles** with secure authentication and session management.

---

## Features
- User Registration & Login
- Role-based access (Donor / Admin)
- Session management (Login / Logout)
- Cause management (view & manage causes)
- Admin dashboard
- Secure database connectivity using JDBC
- MVC architecture with DAO layer

---

## Technologies Used
- Java
- JSP & Servlets
- JDBC
- MySQL
- Apache Tomcat 9
- HTML / CSS

---

## Project Structure
DonationPlatform/
├── src/com/donationplatform
│ ├── controller
│ ├── dao
│ ├── model
│ └── utils
├── WebContent
│ ├── login.jsp
│ ├── register.jsp
│ ├── dashboard.jsp
│ ├── admin-dashboard.jsp
│ └── WEB-INF/web.xml
├── database
│ └── database.sql.txt
├── lib
│ └── javax.servlet-api-4.0.1.jar


---

## How to Run
1. Import the project into VS Code / Eclipse
2. Configure Apache Tomcat 9
3. Create the database using `database.sql.txt`
4. Update database credentials in `DBConnection.java`
5. Run the project on Tomcat server

---

