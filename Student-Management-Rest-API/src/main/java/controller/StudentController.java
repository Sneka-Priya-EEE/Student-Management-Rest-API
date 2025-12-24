package controller;



import org.springframework.web.bind.annotation.*;

import model.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students") 
public class StudentController {
	
     private List<Student> students = new ArrayList<>();

    @PostMapping
    public String addStudent(@RequestBody Student student) {
         students.add(student);
         return"Student added successfully!!";

    }
  // get
    
    // READ ALL (GET)
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // READ BY ID (GET)
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        
		for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return "Student not found";
    }
//update 
    
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id ,@RequestBody Student student) {
    	for (Student s : students) {
    		if(s.getId() == id ) {
    			s.setName(student.getName());
    			s.setCourse(student.getCourse());
    			s.setDept(student.getDept());
    			s.setClg(student.getClg());
    			s.setCity(student.getCity());
    			s.setFees(student.getFees());
    			return "Student updated Successfully!!";    			
    			
    		}
    	}
    	return"Student not found";
    }
    
    //delete
    
    @DeleteMapping("{id}")
    public String deleteStudent(@PathVariable int id) {
    	for(Student s : students) {
    		 if (s.getId() == id) {
                 students.remove(s);
                 return "Student deleted successfully";
             }
         }
         return "Student not found";
     }
    	}
    





