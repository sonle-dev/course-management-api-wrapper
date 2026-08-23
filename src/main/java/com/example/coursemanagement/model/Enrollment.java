package com.example.coursemanagement.model;

public class Enrollment {
    private Long id;
    private Long courseId;
    private String studentName;
    private String enrollmentDate;

    public Enrollment() {}

    public Enrollment(Long id, Long courseId, String studentName, String enrollmentDate) {
        this.id = id;
        this.courseId = courseId;
        this.studentName = studentName;
        this.enrollmentDate = enrollmentDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(String enrollmentDate) { this.enrollmentDate = enrollmentDate; }
}