package com.polling.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.polling.demo.entity.Student;
import com.polling.demo.entity.Teacher;
import com.polling.demo.repository.StudentRepository;
import com.polling.demo.repository.TeacherRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @PostMapping("/student/register")
    public Student registerStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PostMapping("/teacher/register")
    public Teacher registerTeacher(@RequestBody Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @PostMapping("/student/login")
    public Object studentLogin(@RequestBody Student student) {
        Student existingStudent =
                studentRepository.findByEmailAndPassword(student.getEmail(), student.getPassword());

        if (existingStudent == null) {
            return "Invalid Student Email or Password";
        }

        return existingStudent;
    }

    @PostMapping("/teacher/login")
    public Object teacherLogin(@RequestBody Teacher teacher) {
        Teacher existingTeacher =
                teacherRepository.findByEmailAndPassword(teacher.getEmail(), teacher.getPassword());

        if (existingTeacher == null) {
            return "Invalid Teacher Email or Password";
        }

        return existingTeacher;
    }
}