package com.course.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String courseName;
    private String description;

//    // List of student IDs enrolled in this course
//    @ElementCollection // See
//    private List<Long> studentIds;
    
     public Course() {
		super();
	}    
    
	public Course(Long id, String courseName, String description) {
		super();
		this.id = id;
		this.courseName = courseName;
		this.description = description;		
	}

	// Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

