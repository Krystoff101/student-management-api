package com.krystoff.studentmanagement.service;

import com.krystoff.studentmanagement.exception.StudentNotFoundException;
import com.krystoff.studentmanagement.model.Student;
import com.krystoff.studentmanagement.repository.StudentRepositoy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepositoy studentRepositoy;

    public StudentService(StudentRepositoy studentRepositoy) {
        this.studentRepositoy = studentRepositoy;
    }

    public List<Student> findAll(){
        return studentRepositoy.findAll();
    }

    public Student findById(Long id){
        return studentRepositoy.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id:" + id));
    }

    public Student create(Student student){
        return studentRepositoy.save(student);
    }

    public Student update(Long id, Student updated){
        Student existing = findById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setGrade(updated.getGrade());
        return studentRepositoy.save(existing);
    }
    public void delete(Long id){
        Student existing = findById(id);
        studentRepositoy.delete(existing);
    }
}
