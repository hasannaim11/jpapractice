package com.example.projectjpa.Repository;

import com.example.projectjpa.entity.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepositorys extends JpaRepository<student, Long> {

}
