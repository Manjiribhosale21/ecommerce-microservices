# 🛒 E-Commerce Microservices System

This project demonstrates a **Spring Boot Microservices Architecture** implementing core backend functionalities such as **Order Management and Payment Processing** using modern industry practices.

---

## 🚀 🔥 Features

✅ Microservices architecture using Spring Boot  
✅ Service-to-service communication using **Feign Client**  
✅ Service discovery using **Eureka Server**  
✅ Load balancing with multiple service instances  
✅ RESTful APIs for order and payment operations  
✅ Database integration using PostgreSQL  
✅ Clean layered architecture (Controller, Service, Repository)  

---

## 🧩 🏗️ Microservices Included

### 1. Order Service
- Handles order placement
- Communicates with Payment Service
- Uses Feign Client for API calls

### 2. Payment Service
- Processes payments
- Stores payment details in DB
- Supports multiple instances for load balancing

### 3. Eureka Server
- Registers all services
- Enables service discovery
- Helps in load balancing

---

## ⚙️ 🛠️ Technologies Used

- Java 17  
- Spring Boot  
- Spring Cloud (Eureka, OpenFeign)  
- REST APIs  
- PostgreSQL  
- Maven  
- Git & GitHub  

---

## 🔄 🔗 Architecture Flow
Client
↓
Order Service
↓
Feign Client
↓
Eureka Server
↓
Payment Service (Multiple Instances)
↓
Database
---

## ⚡ ✅ Load Balancing

- Multiple instances of Payment Service run on:
  - `8082`
  - `8083`
- Requests are distributed automatically using **Spring Cloud Load Balancer**

---

## 🚀 ▶️ How to Run Project

### ✅ 1. Start Eureka Server

http://localhost:8761

---

### ✅ 2. Start Payment Service

Run two instances:


Instance 1 → port 8082
Instance 2 → port 8083 (-Dserver.port=8083)

---

### ✅ 3. Start Order Service

Runs on port 8081

---

### ✅ 4. Test API


POST http://localhost:8081/order/place?orderId=1&amount=1000

---

## ✅ ✅ Expected Output

- Payment handled by different instances:

Payment from port: 8082
Payment from port: 8083

---

## 📌 ✅ Key Concepts Demonstrated

- Microservices Architecture  
- Service Discovery  
- Load Balancing  
- Inter-Service Communication  
- REST API Design  

---

## 🎯 ✅ Interview Highlights

This project demonstrates:

✔ Real-world microservices design  
✔ Feign vs RestTemplate usage  
✔ Load balancing implementation  
✔ Eureka Service Discovery  

---

## 📂 ✅ Project Structure


ecommerce-microservices/
│
├── order-service/
├── payment-service/
├── eureka-server/
└── README.md

---

## 🚀 ✅ Future Improvements

- Add API Gateway  
- Add Authentication (JWT)  
- Use Docker for containerization  
- Deploy on cloud (AWS / Azure)  

---

## 👩‍💻 Author

**Manjiri Bhosale**  
Graduate Engineer Trainee | Backend Developer  

---

⭐ If you like this project, don't forget to star the repository!
