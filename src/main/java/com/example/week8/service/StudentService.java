package com.example.week8.service;
import com.example.week8.entity.Student;
import com.example.week8.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) { this.studentRepository = studentRepository; }
    public List<Student> search(String name) {
        if (name == null || name.trim().isEmpty()) return studentRepository.findAll();
        return studentRepository.findByNameContaining(name.trim());
    }
    public Student save(Student student) { return studentRepository.save(student); }
    public Student update(Long id, Student student) {
        Student old = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("学生不存在"));
        old.setName(student.getName()); old.setGender(student.getGender()); old.setAge(student.getAge()); old.setMajor(student.getMajor());
        return studentRepository.save(old);
    }
    public void delete(Long id) { studentRepository.deleteById(id); }
}
