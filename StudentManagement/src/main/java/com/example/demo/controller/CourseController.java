package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Course;
import com.example.demo.interfaces.CourseService;

@RestController
public class CourseController {

	@Autowired
	CourseService cs;

	@PostMapping("course")
	ResponseEntity addCourse(@RequestBody Course course) {

		cs.addCourse(course);

		return new ResponseEntity(HttpStatus.CREATED);

	}

	@GetMapping("course/{id}")
	ResponseEntity getCourse(@PathVariable int id) {

		cs.getCourse(id);

		return new ResponseEntity(HttpStatus.OK);
	}

	@GetMapping("courses")
	ResponseEntity getallcourse() {
		cs.getAllCourse();
		return new ResponseEntity(HttpStatus.OK);

	}

	@DeleteMapping("course/{id}")
	ResponseEntity deleteCoure(@PathVariable int id) {
		cs.deleteCourse(id);
		return new ResponseEntity(HttpStatus.OK);
	}

	ResponseEntity updateCourse(@PathVariable int id, String name) {
		cs.updateCourse(id, name);
		return new ResponseEntity(HttpStatus.OK);
	}

}
