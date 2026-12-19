package com.krystoff.studentmanagement.repository;

import com.krystoff.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepositoy extends JpaRepository<Student, Long> {
}
