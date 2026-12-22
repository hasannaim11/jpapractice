package com.example.projectjpa.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "department")
public class department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JoinColumn(nullable = false)
    private String departmentname;

    @OneToMany(
            mappedBy = "department",
            cascade = CascadeType.ALL
    )

    private List<student> students = new ArrayList<>();


    public department() {
    }

    public department(Long id,String departmentname) {
        this.id = id;
        this.departmentname=departmentname;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartmentname() {
        return departmentname;
    }

    public void setDepartmentname(String departmentname) {
        this.departmentname = departmentname;
    }
}
