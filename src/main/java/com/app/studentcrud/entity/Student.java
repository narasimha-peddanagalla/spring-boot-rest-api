package com.app.studentcrud.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "students")
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String email;
    private Integer age;

    //Constructor
    public Student(){

    }

    public Student(String name,String email,Integer age){
        this.name = name;
        this.email = email;
        this.age = age;
    }

    //Getters and Setters

    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public Integer getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }


}
