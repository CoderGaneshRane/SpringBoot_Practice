package com.example.demo.repository;

import com.example.demo.utility.DemoUtility;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DemoRepository extends JpaRepository<DemoUtility, Integer> {
    Optional<DemoUtility> findByName(String name);
}
