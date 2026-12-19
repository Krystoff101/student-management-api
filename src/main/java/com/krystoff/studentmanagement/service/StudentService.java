package com.krystoff.studentmanagement.service;

import com.krystoff.studentmanagement.dto.StudentRequest;
import com.krystoff.studentmanagement.dto.StudentResponse;
import com.krystoff.studentmanagement.exception.StudentNotFoundException;
import com.krystoff.studentmanagement.model.Student;
import com.krystoff.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<StudentResponse> findAll(){
        return studentRepository.findAll().stream().map(StudentResponse::from).toList();
    }

    public StudentResponse findById(Long id){
        Student student  = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id:" + id));
        return StudentResponse.from(student);

    }

    public StudentResponse create(StudentRequest request){
        Student student = new Student(
                request.getEmail(),
                request.getGrade(),
                request.getName()
        );
        Student saved = studentRepository.save(student);
        return StudentResponse.from(saved);
    }

    public StudentResponse update(Long id, StudentRequest request){
        Student existing =  studentRepository.findById(id)
                        .orElseThrow(()-> new RuntimeException("Student not  found with id: " + id));
        existing.setName(request.getName().trim());
        existing.setEmail(request.getEmail().trim());
        existing.setGrade(request.getGrade());
        Student updated = studentRepository.save(existing);
        return StudentResponse.from(updated);
    }
    public void delete(Long id){
        if(!studentRepository.existsById(id)){
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}
