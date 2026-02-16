package com.prac.repository;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prac.entity.Student;

@Repository
@EntityScan("com.prac.entity")
public interface StudentRepository extends JpaRepository<Student, Long> {
                      
}
