package com.course.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.course.entity.Course;
import com.course.service.CourseService;

//CourseController.java
@RestController
@RequestMapping("/courses")
public class CourseController {

 private final CourseService service;

 public CourseController(CourseService service) { this.service = service; }

 @PostMapping
 public Course addCourse(@RequestBody Course course) { return service.addCourse(course); }

 @GetMapping
 public List<Course> getAllCourses() { return service.getAllCourses(); }

 @GetMapping("/{id}")
 public Course getCourse(@PathVariable Long id) { return service.getCourseById(id); }


 
}

