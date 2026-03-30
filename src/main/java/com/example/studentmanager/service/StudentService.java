package com.example.studentmanager.service;

import com.example.studentmanager.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Optional<Student> getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public Student updateStudent(Long id, Student newStudent) {
        Optional<Student> existing = getStudentById(id);

        if (existing.isPresent()) {
            Student student = existing.get();
            student.setName(newStudent.getName());
            student.setAge(newStudent.getAge());
            student.setEmail(newStudent.getEmail());
            return student;
        }
        return null;
    }

    public void deleteStudent(Long id) {
        students.removeIf(s -> s.getId().equals(id));
    }
}
