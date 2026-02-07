package com.java.mainhibernatemany;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;

@Entity
public class Courses {
    @Id
	private Integer RollNUM;
	
	private String Courses;
	
	private Integer CoursePrices;

	
	public Integer getId() {
		return RollNUM;
	}


	public void setId(Integer id) {
		RollNUM = id;
	}


	public String getCourses() {
		return Courses;
	}


	public void setCourses(String courses) {
		Courses = courses;
	}


	public Integer getCoursePrices() {
		return CoursePrices;
	}


	public void setCoursePrices(Integer coursePrices) {
		CoursePrices = coursePrices;
	}


	public Courses() {
		System.out.println("Coorses Constructor invoked");
	}


	@Override
	public String toString() {
		return "Courses [Id=" + RollNUM + ", Courses=" + Courses + ", CoursePrices=" + CoursePrices + "]";
	}
	
	
	
}
