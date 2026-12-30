package com.abhishek.Student_API;

import org.springframework.stereotype.Service;

@Service
public class StudentService {


    public StudentEntity getStudentById(long id){
      return studentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Student Not Found"));
    }

    public String addStudent(StudentRequestDTO student){
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setName(student.getName());
        studentRepository.save(studentEntity);
        return "Student Name: " + student.getName();
    }

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
}
