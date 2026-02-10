 Spring Boot RESTful API Assignment

Student Name: ISHIMWE MURASIRA YVES RENE 
Student ID: 26656  
Course: Spring Boot REST APIs  
Branch Name: restFull_api_26656  

---

 Assignment Overview

This submission contains multiple Spring Boot REST API projects demonstrating REST controller development using proper HTTP methods and status codes.

Each question is implemented as a separate Spring Boot project using:

- Java
- Spring Boot
- Spring Web dependency only
- In-memory Lists (No database)

---


QuestionXApplication.java
```

4. Server starts on:

```
http://localhost:8081
```

5. Test APIs using Postman or browser.

---

 Question 1 — Library Book Management API

 Endpoints

 Get all books
```
GET /api/books
```

 Get book by ID
```
GET /api/books/{id}
```

 Search books by title
```
GET /api/books/search?title=clean
```

 Add a book
```
POST /api/books
```

Sample Body:
```json
{
  "title":"Spring Boot",
  "author":"Craig Walls",
  "isbn":"12345",
  "publicationYear":2023
}
```

 Delete book
```
DELETE /api/books/{id}
```

---

 Question 2 — Student Registration API

 Endpoints

```
GET /api/students
GET /api/students/{id}
GET /api/students/major/{major}
GET /api/students/filter?gpa=3.5
POST /api/students
PUT /api/students/{id}
```

---

 Question 3 — Restaurant Menu API

 Endpoints

```
GET /api/menu
GET /api/menu/{id}
GET /api/menu/category/{category}
GET /api/menu/available?available=true
GET /api/menu/search?name=burger
POST /api/menu
PUT /api/menu/{id}/availability
DELETE /api/menu/{id}
```

---

 Question 4 — E-Commerce Product API

 Endpoints

```
GET /api/products
GET /api/products?page=0&limit=5
GET /api/products/{id}
GET /api/products/category/{category}
GET /api/products/brand/{brand}
GET /api/products/search?keyword=laptop
GET /api/products/price-range?min=100&max=500
GET /api/products/in-stock
POST /api/products
PUT /api/products/{id}
PATCH /api/products/{id}/stock?quantity=50
DELETE /api/products/{id}
```

---

 Question 5 — Task Management API

 Endpoints

```
GET /api/tasks
GET /api/tasks/{id}
GET /api/tasks/status?completed=true
GET /api/tasks/priority/{priority}
POST /api/tasks
PUT /api/tasks/{id}
PATCH /api/tasks/{id}/complete
DELETE /api/tasks/{id}
```

---

 Bonus Question — User Profile API

 Features

- Full CRUD operations  
- Search by username  
- Filter by country  
- Age range filtering  
- Activate/deactivate users  
- Custom response wrapper (ApiResponse)

 Endpoints

```
GET /api/users
GET /api/users/{id}
POST /api/users
PUT /api/users/{id}
DELETE /api/users/{id}
GET /api/users/search?username=john
GET /api/users/country/{country}
GET /api/users/age-range?min=20&max=30
PATCH /api/users/{id}/activate
PATCH /api/users/{id}/deactivate
```

---

 Testing

All endpoints were tested using:

- Postman  
- Browser for GET requests  

Postman screenshots/collections included as required.

---

 Project Structure

```
controller/
model/
MainApplication.java
```

Each question is a separate Spring Boot project as required.

---

 Concepts Demonstrated

- REST API design  
- Spring Boot controllers  
- HTTP methods (GET, POST, PUT, DELETE, PATCH)  
- Path variables & query parameters  
- RequestBody handling  
- ResponseEntity usage  
- Java Streams for filtering  
- Proper HTTP status codes (200, 201, 204, 404)

---

 Conclusion

This assignment demonstrates understanding of:

- RESTful API development  
- Spring Boot fundamentals  
- Handling requests and responses  
- API testing using Postman  

---

