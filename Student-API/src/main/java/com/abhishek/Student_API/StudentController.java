package com.abhishek.Student_API;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
         this.studentService=studentService;
    }

    @GetMapping("/student/{id}")
    public StudentEntity getStudentById(@PathVariable long id){
      return studentService.getStudentById(id);
    }
}
