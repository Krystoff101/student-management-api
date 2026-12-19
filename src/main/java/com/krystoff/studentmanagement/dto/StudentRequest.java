package com.krystoff.studentmanagement.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class StudentRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "Grade is required")
    @DecimalMin(value = "1.0", message = "Grade must be at least 1.0")
    @DecimalMax(value = "5.0", message = "Grade must be at most 5.0")
    private BigDecimal  grade;

    public StudentRequest(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getGrade() {
        return grade;
    }

    public void setGrade(BigDecimal grade) {
        this.grade = grade;
    }
}
