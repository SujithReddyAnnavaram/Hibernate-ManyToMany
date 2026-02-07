package com.java.mainhibernatemany;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Students {
	
	@Id
	private Integer RollNum;
	
	private String Name;
	
	private String Surname;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private Set<Courses> course;
	
	public Students() {
		System.out.println("Student constructer invoked");
	}
	
	

	public Integer getRollNum() {
		return RollNum;
	}



	public void setRollNum(Integer rollNum) {
		RollNum = rollNum;
	}



	public String getName() {
		return Name;
	}



	public void setName(String name) {
		Name = name;
	}



	public String getSurname() {
		return Surname;
	}



	public void setSurname(String surname) {
		Surname = surname;
	}



	public Set<Courses> getCourse() {
		return course;
	}



	public void setCourse(Set<Courses> course) {
		this.course = course;
	}



	@Override
	public String toString() {
		return "Students [RollNum=" + RollNum + ", Name=" + Name + ", Surname=" + Surname + ", course=" + course + "]";
	}


}
