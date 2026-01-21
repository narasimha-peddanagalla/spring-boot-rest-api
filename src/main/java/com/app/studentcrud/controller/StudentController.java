package com.app.studentcrud.controller;

import com.app.studentcrud.entity.Student;
import com.app.studentcrud.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    //Constructor Injection
    public StudentController(StudentService service){
        this.service = service;
    }

    //CREATE Student
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
       Student createdStd =  service.createStudent(student);
       //Return the Created Student and HTTP Status Code
        return new ResponseEntity<>(createdStd,HttpStatus.CREATED);
    }

    //GET ALL Students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.ok(service.getAllStudents());
    }

    //GET Student By Id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id){

        Student student = service.getStudentById(id);

        //If Student Not Exist
        if(student == null){
            return ResponseEntity.notFound().build();
        }

        //If Exists
        return ResponseEntity.ok(student);
    }


    //UPDATE Student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudentById(@PathVariable Long id,@RequestBody Student student){

        Student updatedStd = service.updateStudent(id,student);

        if(updatedStd == null){

            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    //DELETE Student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        boolean deleted = service.deleteStudent(id);

        if(!deleted){
            return ResponseEntity.notFound().build();
        }

        //If Deleted
        return ResponseEntity.noContent().build();
    }
}
