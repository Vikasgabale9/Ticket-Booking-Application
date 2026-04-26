# 🚆 Ticket Booking Application

A web-based **Ticket Booking Application** built using **Spring Boot, Spring MVC, Thymeleaf, and WebClient**.
This application allows users to book tickets and view all booked tickets by consuming an external REST API.

---

## 🚀 Features

* Book tickets using a simple form
* Fetch and display all booked tickets
* Integration with external API using **WebClient**
* Clean MVC architecture (Controller → Service → View)
* Dynamic UI rendering using Thymeleaf

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot, Spring MVC
* **Frontend:** Thymeleaf
* **API Client:** Spring WebClient
* **Build Tool:** Maven

---

## 📂 Project Structure

```id="3b7xq2"
controller/
service/
req/        (Request DTO - Passenger)
res/        (Response DTO - Ticket)
templates/
```

---

## 🔗 Application Flow

1. User opens booking form (`/book-form`)
2. Enters passenger details
3. Submits form → `/book`
4. Application calls external API using WebClient
5. Receives ticket response
6. Displays booked ticket details
7. User can view all tickets via `/tickets`

---

## 🌐 External API Used

* POST → `https://www.classes.ashokit.in/ticket`
* GET → `https://www.classes.ashokit.in/tickets`

---

## ▶️ How to Run

1. Clone repository:

```id="t5v8k1"
git clone https://github.com/Vikasgabale9/your-repo-name.git
```

2. Open in **STS / IntelliJ**

3. Run Spring Boot application

4. Open browser:

```id="v8c2rm"
http://localhost:8080/book-form
```

---

## 📌 Example Request (Passenger JSON)

```json id="p1k3rz"
{
  "name": "Vikas",
  "from": "Pune",
  "to": "Mumbai",
  "doj": "2026-05-01",
  "trainNo": "12345"
}
```

---

## 📌 Example Response (Ticket JSON)

```json id="t8z1mn"
{
  "ticketId": 101,
  "status": "CONFIRMED",
  "name": "Vikas",
  "from": "Pune",
  "to": "Mumbai",
  "doj": "2026-05-01",
  "trainNo": "12345"
}
```

---

## 🚀 Future Improvements

* Convert to **Reactive Programming (Mono/Flux)**
* Add **Error Handling for API failures**
* Add **Validation (Form Validation)**
* Add **User Authentication (JWT)**
* Store tickets in local database

---

## 👨‍💻 Author

**Vikas Gabale**

---

## ⭐ Project Highlights

* Integration with external REST API
* Use of **Spring WebClient (modern HTTP client)**
* Clean MVC architecture
* Real-time ticket booking flow

---
