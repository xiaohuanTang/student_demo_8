package com.example.week8.controller;
import com.example.week8.annotation.OperationLog;
import com.example.week8.entity.Student;
import com.example.week8.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) { this.studentService = studentService; }
    @GetMapping
    @OperationLog("查询学生列表")
    public List<Student> list(@RequestParam(required = false) String name) { return studentService.search(name); }
    @PostMapping
    @OperationLog("新增学生信息")
    public Student add(@RequestBody Student student) { return studentService.save(student); }
    @PutMapping("/{id}")
    @OperationLog("修改学生信息")
    public Student update(@PathVariable Long id, @RequestBody Student student) { return studentService.update(id, student); }
    @DeleteMapping("/{id}")
    @OperationLog("删除学生信息")
    public String delete(@PathVariable Long id) { studentService.delete(id); return "删除成功"; }
}
