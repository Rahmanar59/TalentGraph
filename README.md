# TalentGraph
AI-Powered Skill Intelligence and Career Path Recommendation Platform

## Stack
- Frontend: React + Vite + JavaScript
- Backend: Java 21 + Spring Boot 3 + Maven
- Database: MySQL 8

## Prerequisites
- Node.js 20+
- Java 21 JDK
- MySQL 8

## 1. Configure MySQL
Create a database:
```sql
CREATE DATABASE talentgraph;
```

Set environment variables before starting the backend:
- `DB_USERNAME` (default: root)
- `DB_PASSWORD` (your MySQL password)
- `DB_URL` (optional; default: jdbc:mysql://localhost:3306/talentgraph)
- `JWT_SECRET` (optional; use a long random secret in production)

## 2. Start backend
Open a terminal in `backend`:
```bash
mvn spring-boot:run
```
Backend runs at http://localhost:8080

## 3. Start frontend
Open another terminal in `frontend`:
```bash
npm install
npm run dev
```
Frontend runs at http://localhost:5173

## Included in this starter
- Student/recruiter registration and login
- BCrypt password hashing
- Job creation and job listing
- Candidate skill profile
- Explainable skill-based job matching
- Dashboard summaries
- Resume PDF upload endpoint and text extraction using PDFBox
- Local rule-based career suggestions (works without paid APIs or API keys)

## Important
This is a functional MVP foundation, not a production deployment. Before public deployment, add stronger token/session security, rate limiting, email verification, consent workflows, virus scanning for uploads, and production secret management.
