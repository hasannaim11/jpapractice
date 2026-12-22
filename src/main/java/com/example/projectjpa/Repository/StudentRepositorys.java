package com.example.projectjpa.Repository;

import com.example.projectjpa.entity.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepositorys extends JpaRepository<student, Long> {

}
