package com.app.studentcrud.service;

import com.app.studentcrud.entity.Student;
import com.app.studentcrud.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    private StudentRepository repo; //DI

    //Constructor Injection
    public StudentService(StudentRepository repo){
        this.repo = repo;
    }

    //CREATE STUDENT - SAVE
    public Student createStudent(Student student){
        return repo.save(student);
    }

    //READ - Get All Students
    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    //READ BY ID - Get Student By Id
    public Student getStudentById(Long id){
        return repo.findById(id).orElse(null);
    }

    //UPDATE - Update Student
    public Student updateStudent(Long id,Student updatedStd){

        Student existingStd = repo.findById(id).orElse(null);

        //iF ID not exist
        if(existingStd == null){
            return null;
        }
        //Debugging
        System.out.println("Incoming name = " + updatedStd.getName());
        System.out.println("Incoming email = " + updatedStd.getEmail());
        System.out.println("Incoming age = " + updatedStd.getAge());

        //Or Update
        //Update only if the fields are not empty
        if(updatedStd.getName() != null){
            existingStd.setName(updatedStd.getName());
        }

        if(updatedStd.getEmail() != null){
            existingStd.setEmail(updatedStd.getEmail());
        }

        if(updatedStd.getAge() != null){
            existingStd.setAge(updatedStd.getAge());
        }


        return repo.save(existingStd);
    }

    //DELETE - Delete Student
    public boolean deleteStudent(Long id){

        Student student = repo.findById(id).orElse(null);

        //If ID is not exist
        if(student == null){
            return false;
        }

        //Else Exist
        repo.deleteById(id);
        return true;
    }



}
