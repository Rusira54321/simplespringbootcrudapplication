package controller;

import entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService service;

    @GetMapping
    public ResponseEntity<?> getAllStudents()
    {
        try {
            List<Student> students = service.getAllStudents();
            return ResponseEntity.ok(students);
        }catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable Long id)
    {
        try {
            Student student = service.getStudentById(id);
            return ResponseEntity.ok(student);
        }catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody Student student)
    {
        try{
            Student savedStudent = service.saveStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
        }catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@RequestBody Student student,@PathVariable Long id)
    {
        try{
            Student existing = service.getStudentById(id);
            if(existing!=null)
            {
                existing.setName(student.getName());
                existing.setAge(student.getAge());
                existing.setEmail(student.getEmail());
                Student updatedStudent  = service.saveStudent(existing);
                return ResponseEntity.ok(updatedStudent);
            }
            else{
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
        }catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id)
    {
        try {
            String result = service.deleteStudent(id);
            if (result.contains("Student not found with id: " + id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
            } else if (result.contains("Failed to delete with id:" + id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
            }
            return ResponseEntity.ok(result);
        }catch (RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
