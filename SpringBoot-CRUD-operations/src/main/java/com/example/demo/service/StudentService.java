package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {
	
StudentRepository studentRepo;
	
	public StudentService(StudentRepository studentRepo) {
		this.studentRepo = studentRepo;
	}
	
	public void createStudent(Student st) {
		studentRepo.save(st);
	}
	
	public Student getStudent(int roll) {
//		Optional<Student> st = studentRepo.findById(roll);
//		if (st != null) {
//			return (Student)st;
//		} else {
//			return null;
//		}
		Student st = studentRepo.findById(roll).orElse(null); // If the roll number present in the database then return the student details otherwise return null
		return st;
		
	}
	
	public List<Student> getAllStudent() {
		List<Student> studentList = studentRepo.findAll();
		return studentList;
	}
	
	public void updateStudent(Student st) {
		studentRepo.save(st); // create and update are same
	}
	
	public void deleteStudent(int roll) {
		studentRepo.deleteById(roll);
	}
}
