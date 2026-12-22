package com.example.projectjpa.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "course")
public class course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String coursename;

    @ManyToMany(mappedBy = "course")
    private List<student> students;

    public course() {
    }

    public course(Long id, String coursename) {
        this.id = id;
        this.coursename = coursename;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }
}
