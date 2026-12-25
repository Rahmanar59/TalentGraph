# Database Design

Initial MVP tables are managed by Spring Data JPA:
- `users`: identity, email, password hash, role
- `student_profiles`: education, college, graduation year, CGPA
- `student_skills`: skills belonging to a student
- `jobs`: recruiter-owned job postings and requirements
- `job_applications`: candidate applications
- `resumes`: uploaded resume metadata

Relationships:
- User 1:1 StudentProfile
- User 1:N Jobs (for recruiter-owned postings)
- StudentProfile 1:N StudentSkills
- User 1:N JobApplications
- Job 1:N JobApplications

JPA uses `ddl-auto=update` for local development. Use versioned migrations before production.
