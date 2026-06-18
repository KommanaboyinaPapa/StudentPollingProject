package com.polling.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.polling.demo.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Student findByEmailAndPassword(String email, String password);

}