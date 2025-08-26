# Loan Repayment Schedule API

This Spring Boot application provides REST APIs to calculate a loan repayment schedule (Monthly or Weekly) based on:
- Loan Amount
- Tenure (in months)
- Rate of Interest (ROI)
- Repayment Type (`MONTHLY` or `WEEKLY`)

The API generates an installment-wise repayment plan with details such as opening balance, interest, EMI, closing balance, and due dates.

---

## Features
- Calculate repayment schedule using simple interest
- Supports Monthly and Weekly repayment types
- Input validation (loan amount and tenure must be positive)
- Clean API design with Spring Boot REST Controller

---

## Tech Stack
- Java 17
- Spring Boot 3.x
- Maven

---

## How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.5+

### 1. Clone the repository
```bash
git clone https://github.com/sejalseth/loanrepaymentschedule.git
cd loanrepaymentschedule
```

### 2. Build the project
```bash
mvn clean install
```

### 3. Run the Spring Boot application
```bash 
mvn spring-boot:run
java -jar target/loan-repayment-schedule-0.0.1-SNAPSHOT.jar
```

## API Endpoints

### Calculate Repayment Schedule
```bash
POST http://localhost:8080/api/loans/schedule
```

#### Request Body
```json
{
  "loanAmount": 12000,
  "tenure": 12,
  "rateOfInterest": 12,
  "repaymentType": "MONTHLY"
}

```

#### Sample Response
```json
[
  {
    "installmentNo": 1,
    "dueDate": "26-08-2025",
    "dayOfWeek": "TUESDAY",
    "openingBalance": 12000.0,
    "interest": 120.0,
    "emi": 1000.0,
    "closingBalance": 11000.0
  },
  {
    "installmentNo": 2,
    "dueDate": "26-09-2025",
    "dayOfWeek": "FRIDAY",
    "openingBalance": 11000.0,
    "interest": 110.0,
    "emi": 1000.0,
    "closingBalance": 10000.0
  }
]
```

## Project Structure
```bash
src/main/java/com/example/loanrepaymentschedule
│── controller/LoanController.java
│── service/LoanService.java
│── dto/LoanRequest.java
│── dto/ScheduleEntry.java
│── LoanScheduleApplication.java
```