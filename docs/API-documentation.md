# REST API Documentation & Integration Specification

**Base URL**: `http://localhost:8080/api`  
**Authentication**: Bearer JWT token in HTTP `Authorization` Header (`Authorization: Bearer <JWT_TOKEN>`)

---

## 1. Authentication Endpoints (`/api/auth`)

### 1.1 User Login
- **Endpoint**: `POST /api/auth/login`
- **Access**: Public
- **Request Body**:
```json
{
  "username": "admin@example.com",
  "password": "admin123"
}
```
- **Success Response (200 OK)**:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "tokenType": "Bearer",
    "userId": 1,
    "username": "admin",
    "email": "admin@example.com",
    "fullName": "System Administrator",
    "role": "ADMIN",
    "studentId": null,
    "teacherId": null,
    "department": null,
    "semester": null
  },
### 1.2 User Registration
- **Endpoint**: `POST /api/auth/register`
- **Access**: Public
- **Request Body (Student Example)**:
```json
{
  "username": "vikram_roy",
  "email": "vikram.roy@example.com",
  "password": "password123",
  "fullName": "Vikramaditya Roy",
  "role": "STUDENT",
  "phone": "+91 98765 43210",
  "department": "Computer Science",
  "rollNumber": "CS2024-026",
  "semester": 3,
  "section": "A",
  "dateOfBirth": "2004-05-15"
}
```
- **Success Response (200 OK)**: Returns authenticated `AuthResponse` with JWT token and automatically initializes the student/teacher profile in the database.

---

## 2. Student Management Endpoints (`/api/students`)

### 2.1 Get All Students
- **Endpoint**: `GET /api/students?search={query}&semester={sem}`
- **Access**: Role `ADMIN`, `TEACHER`
- **Response**: Array of `StudentDTO` objects with summary GPA, attendance %, and AI risk level.

### 2.2 Create Student
- **Endpoint**: `POST /api/students`
- **Access**: Role `ADMIN`
- **Request Body**:
```json
{
  "rollNumber": "CS2024-026",
  "name": "Arjun Kapoor",
  "email": "arjun.kapoor@example.com",
  "phone": "+91 98111 22233",
  "department": "Computer Science",
  "semester": 3,
  "section": "A"
}
```

---

## 3. Marksheet & Grading Endpoints (`/api/marks`)

### 3.1 Save or Update Student Mark Record
- **Endpoint**: `POST /api/marks`
- **Access**: Role `ADMIN`, `TEACHER`
- **Request Body**:
```json
{
  "studentId": 1,
  "subjectId": 1,
  "internalMarks": 18.5,
  "assignmentMarks": 9.0,
  "practicalMarks": 18.0,
  "midtermMarks": 17.5,
  "finalExamMarks": 27.0
}
```
- **Response**: Returns calculated total marks ($90.0$), percentage ($90.0\%$), grade (`A+`), grade point ($10.0$), and pass status (`true`). Automatically triggers ML risk forecast recalibration.

### 3.2 Save Batch Marks
- **Endpoint**: `POST /api/marks/batch`
- **Access**: Role `ADMIN`, `TEACHER`
- **Request Body**: Array of mark evaluation records for an entire subject class.

---

## 4. Machine Learning & AI Endpoints (`/api/ml`)

### 4.1 Trigger ML Prediction for a Student
- **Endpoint**: `POST /api/ml/predict/student/{studentId}`
- **Access**: Authenticated
- **Response**:
```json
{
  "success": true,
  "message": "ML prediction and AI recommendations generated successfully",
  "data": {
    "student_id": 1,
    "student_name": "Aarav Mehta",
    "roll_number": "CS2024-001",
    "prediction": {
      "predicted_score": 93.45,
      "predicted_grade": "A+",
      "risk_level": "LOW_RISK",
      "confidence_score": 0.94,
      "model_version": "v1.0-randomforest",
      "factors": {
        "attendance_factor": "+0.20",
        "internal_assessment": "Consistent"
      }
    },
    "recommendations": [
      {
        "type": "POSITIVE_REINFORCEMENT",
        "priority": "LOW",
        "text": "Outstanding trajectory across all core modules! Maintain current study habits.",
        "action": "Consider exploring competitive programming or undergraduate research."
      }
    ]
  }
}
```

### 4.2 Run Batch Global ML Prediction
- **Endpoint**: `POST /api/ml/predict/batch`
- **Access**: Role `ADMIN`

---

## 5. Official Reports & Transcripts (`/api/reports`)

### 5.1 Generate Academic Transcript
- **Endpoint**: `GET /api/reports/transcript/student/{studentId}?semester={sem}`
- **Access**: Authenticated
- **Response**: Full institutional transcript payload with course breakdowns, GPA, percentage, and honors verdict.
