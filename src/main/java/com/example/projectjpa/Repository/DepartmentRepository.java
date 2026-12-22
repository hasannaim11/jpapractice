package com.example.projectjpa.Repository;

import com.example.projectjpa.entity.department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<department,Long> {
}
