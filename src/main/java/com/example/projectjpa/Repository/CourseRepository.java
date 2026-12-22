package com.example.projectjpa.Repository;

import com.example.projectjpa.entity.course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<course,Long> {
}
