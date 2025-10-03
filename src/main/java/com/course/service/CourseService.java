package com.course.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.course.entity.Course;
import com.course.repository.CourseRepository;

//CourseService.java
@Service
public class CourseService {

 private final CourseRepository courseRepo;

 public CourseService(CourseRepository courseRepo) {
     this.courseRepo = courseRepo;
 }

 public Course addCourse(Course course) { return courseRepo.save(course); }

 public List<Course> getAllCourses() { return courseRepo.findAll(); }

 public Course getCourseById(Long id) { return courseRepo.findById(id).orElse(null); }



}

