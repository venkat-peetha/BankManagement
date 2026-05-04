# Bank Management Application

A backend Bank Management Application built using Java and Spring Boot to manage customer accounts and perform core banking operations such as account creation, balance management, deposit, withdrawal, fund transfer, and account deletion.

This project is designed using clean layered architecture and follows standard backend development practices with RESTful APIs, exception handling, and database integration.

---

## Features

* Create new bank account
* Get account details by account number
* Get all account details
* Deposit money into account
* Withdraw money from account
* Transfer money between accounts
* Delete account
* Handle insufficient balance
* Handle account not found exceptions

---

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Postman

---

## Project Architecture

This project follows layered architecture:

* **Controller** → Handles HTTP requests and API endpoints
* **Service** → Contains business logic
* **Repository** → Handles database operations
* **Model** → Represents entity classes
* **Exception** → Handles custom and global exceptions

---

## API Endpoints

### Create Account

* **Method:** `POST`
* **URL:** `/api/accounts`

### Get Account By Account Number

* **Method:** `GET`
* **URL:** `/api/accounts/{accountNumber}`

### Get All Accounts

* **Method:** `GET`
* **URL:** `/api/accounts`

### Deposit Money

* **Method:** `PUT`
* **URL:** `/api/accounts/deposit/{accountNumber}?amount=2000`

### Withdraw Money

* **Method:** `PUT`
* **URL:** `/api/accounts/withdraw/{accountNumber}?amount=1000`

### Transfer Money

* **Method:** `PUT`
* **URL:** `/api/accounts/transfer?fromAccount=ACC1001&toAccount=ACC1002&amount=1500`

### Delete Account

* **Method:** `DELETE`
* **URL:** `/api/accounts/{accountNumber}`

---

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE bankdb;
```

Update your `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bankdb
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

---

## How to Run

1. Clone the repository
2. Open the project in IntelliJ IDEA / STS
3. Configure MySQL in `application.properties`
4. Create database `bankdb`
5. Run the Spring Boot application
6. Test APIs using Postman

---

## API Testing

All APIs were tested using Postman for:

* Request mapping
* Response handling
* Query parameters
* Error handling
* Exception responses

---

## Learning Outcomes

Through this project, I gained practical experience in:

* REST API development
* Backend architecture
* Service layer design
* Exception handling
* Database integration
* API testing with Postman
* Spring Boot project structure

---

## Future Enhancements

* Add transaction history
* Add DTO layer
* Add validation
* Add authentication and authorization
* Add Swagger API documentation

---

## Author

**Venkateswarlu Peetha**
