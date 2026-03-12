package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Course;
import com.example.demo.interfaces.CourseService;
import com.example.demo.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	CourseRepository cr;

	@Override
	public void addCourse(Course course) {
		cr.save(course);

	}

	@Override
	public Course getCourse(int id) {

		return cr.findById(id).get();
	}

	@Override
	public List<Course> getAllCourse() {
		// TODO Auto-generated method stub
		return cr.findAll();
	}

	@Override
	public void deleteCourse(int id) {
		cr.deleteById(id);

	}

	@Override
	public Course updateCourse(int id, String name) {
		Course course = cr.findById(id).get();
		course.setCoursename(name);
		return course;
	}

}
