# 🔗 Kalcer Coffee REST API

## 📖 Description
This project is a RESTful API built using Spring Boot for managing the Kalcer Coffee application.

It supports authentication, role-based access (Admin & User), and CRUD operations for employee and user management.

## 🎯 Features

### 🔐 Authentication
- Login system
- Register system (for users only)

### 👤 Role-Based Access
- **Admin**
  - Access to Owner Dashboard
  - Manage employees
  - Manage users

- **User**
  - Access to landing page

---

## 🧩 System Flow

1. User opens login/register page  
2. User logs in:
   - If **Admin** → redirected to Owner Dashboard  
   - If **User** → redirected to Landing Page  
3. Admin can:
   - Manage employee data  
   - Manage users  
4. All changes are stored in MySQL database  

---

## 📊 Admin Features

### 👨‍💼 Employee Management
- Add employee
- Edit employee
- Delete employee

Employee types:
- Full-time
- Part-time

---

### 👥 User Management
- Add user
- Delete user

📌 Notes:
- Users can register via the register page  
- Registered users automatically get **User role**  
- Admin must be created manually in the database  

---

## 🛠️ Tech Stack
- Java (Spring Boot)
- Maven
- MySQL
- Docker (optional)

---

## 🚀 How to Run

### 1. Start MySQL
Make sure MySQL is running and database is ready.

---

### 2. Run Backend (Maven)
```bash
./mvnw spring-boot:run
```
### 3. Access API with Endpoint or NOT
Without an End Point: http://localhost:8080
using an End Point:  http://localhost:8080/login

## 🧪 How to Test
Use:

Browser
Postman

## 📌 Important Notes
This project uses role-based authentication
Admin must be created manually in the database
Apache is not required for this project

## 📸 Screenshots
-Database
![Database-kalcer_db](https://github.com/user-attachments/assets/1bc8d4a1-1d10-4a53-bcc0-ca811a44d655)

- Login Page
<img width="2559" height="1545" alt="image" src="https://github.com/user-attachments/assets/69235fa0-17d0-471a-86fc-c7f13679a596" />

- Dashboard Admin
<img width="2559" height="1535" alt="image" src="https://github.com/user-attachments/assets/52154261-1877-44b5-8fc4-18590d0617c0" />

- Landing Page User
<img width="2559" height="1538" alt="image" src="https://github.com/user-attachments/assets/2d786317-6357-4010-a085-09fdab3185d3" />

## 👨‍💻 Author

Affan Baihaqi
