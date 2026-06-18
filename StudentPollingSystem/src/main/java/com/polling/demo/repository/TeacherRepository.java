package com.polling.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.polling.demo.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    Teacher findByEmailAndPassword(String email, String password);

}