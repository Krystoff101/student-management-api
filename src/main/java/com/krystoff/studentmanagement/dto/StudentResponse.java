package com.krystoff.studentmanagement.dto;

import com.krystoff.studentmanagement.model.Student;

import java.math.BigDecimal;

public class StudentResponse {

    private final long id;
    private final String name;
    private final String email;
    private final BigDecimal grade;

    public StudentResponse(long id, String name, String email, BigDecimal grade) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.grade = grade;
    }
    public static StudentResponse from(Student student){
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getGrade()
        );
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getGrade() {
        return grade;
    }
}
