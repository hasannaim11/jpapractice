package com.example.projectjpa.Repository;

import com.example.projectjpa.entity.address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<address,Long> {
}
