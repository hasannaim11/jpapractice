package com.example.projectjpa.entity;


import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import org.hibernate.annotations.DialectOverride;

import java.util.List;

@Entity
@Table(name = "student")
public class student{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 100)
    private String name;

    private int age;
    @Column(nullable = false,length = 100)
    private String email;

    @Enumerated(EnumType.STRING)
    private StudentStatus studentStatus;

    @OneToOne(cascade = CascadeType.ALL)
    private address address;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private department department;

    @ManyToMany
    @JoinTable(
            name="student_course",
    joinColumns =
    @JoinColumn(name = "student_id"),
    inverseJoinColumns = @JoinColumn(name = "course_id"))
    private List<course> courses;

    @Version
   private Long version;

    public student() {
    }

    public student(Long id, String name, int age, String email) {
        this.id = id;
        this.name =name;
        this.age=age;
        this.email=email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}




