package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	
StudentService studentServ;
	
	public StudentController(StudentService studentServ) {
		this.studentServ = studentServ;
	}
	
	@PostMapping("/create")
	public String create(@RequestBody Student st) { // @RequestBody - the client always send the input in JSON object format 
													// JSON object should be taken in the format of @RequestBody
		studentServ.createStudent(st);
		return "Student is saved.";
	}
	
	@GetMapping("/get/{roll}")
	public Student get(@PathVariable int roll) {
		Student st = studentServ.getStudent(roll);
		return st;
	}
	
	@GetMapping("/getall")
	public void getAll() {
		studentServ.getAllStudent();
	}
	
	@PutMapping("/update/{roll}")
	public String update(@PathVariable int roll, @RequestBody Student st) {
		st.setRoll(roll);
		studentServ.updateStudent(st);
		return "Student is updted.";
	}
	
	@DeleteMapping("/delete/{roll}")
	public String delete(@PathVariable int roll) {
		studentServ.deleteStudent(roll);
		return "Student is deleted.";
	}
}
