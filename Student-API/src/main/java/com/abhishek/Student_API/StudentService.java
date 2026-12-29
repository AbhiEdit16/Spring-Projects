package com.abhishek.Student_API;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public String getStudentById(long id){
        return "Student Id: "+id;
    }

    public String addStudent(StudentRequestDTO student){
     return "Student Name: "+student.getName();
    }
}
