package in.SpringBoot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.SpringBoot.enitiy.Student;
import in.SpringBoot.service.StudentService;

@org.springframework.stereotype.Controller
public class Controller {
    
	@Autowired
	private StudentService service;
	
	
	@GetMapping("/students")
	public String getAllStudents(Model model) {
		model.addAttribute("students", service.getAllStudents());
		return "students";
		}
	
	@GetMapping("students/new")
	public String createStudetFrom(Model model) {
		Student student=new Student();//to hold the student object
		model.addAttribute("students",student);
		return "create-student";
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		service.saveStudent(student);
		return "redirect:/students";
	}
	
	@GetMapping("/students/edit/{id}")
	public String editStudentFrom(@PathVariable int id,Model model) {
		model.addAttribute("student", service.getById(id));
		
		return "edit_student";
		
	}
	
	@PostMapping("/students/edit/{id}")
	public String updateStudent(@PathVariable int id,@ModelAttribute("student") Student student ) {
		
		Student exstingStudent=service.getById(id);
		
		exstingStudent.setFirstName(student.getFirstName());
		exstingStudent.setLastName(student.getLastName());
		exstingStudent.setEmail(student.getEmail());
		
		service.saveStudent(exstingStudent);
		
		return "redirect:/students";	
		
	}
	
	@GetMapping("/students/{id}")	
	public String delerById(@PathVariable int id) {
		service.deleteById(id);
		return "redirect:/students";
	}
	
}
