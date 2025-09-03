package service;

import entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;

    public List<Student> getAllStudents()
    {
        try {
            return repo.findAll();
        }catch(Exception e)
        {
            throw new RuntimeException("Failed to fetch students:" + e.getMessage());
        }
    }

    public Student getStudentById(Long id)
    {
        try {
            return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        }
        catch(Exception e)
        {
            throw new RuntimeException("Error fetching student with id "+id + ":" + e.getMessage());
        }
    }

    public Student saveStudent(Student student)
    {
        try {
            Student savedStudent = repo.save(student);
            if (savedStudent.getId() != null) {
                return savedStudent;
            } else {
                throw new RuntimeException("Failed to save student");
            }
        }catch(Exception e)
        {
            throw new RuntimeException("something went wrong" + e);
        }
    }
    public String deleteStudent(Long id)
    {
        try {
            if (!repo.existsById(id)) {
                return "Student not found with id: " + id;
            }
            repo.deleteById(id);
            if (!repo.existsById(id)) {
                return "Student deleted successfully with id: " + id;
            } else {
                return "Failed to delete with id:" + id;
            }
        }catch(Exception e)
        {
            throw new RuntimeException("Error detecting student with id:"+id + e.getMessage());
        }
    }
}
