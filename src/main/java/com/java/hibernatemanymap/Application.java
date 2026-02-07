package com.java.hibernatemanymap;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.java.mainhibernatemany.Courses;
import com.java.mainhibernatemany.Students;

public class Application {

	public static void main(String[] args) {
		
		Session s=new Configuration().configure().buildSessionFactory().openSession();
		
		System.out.println(s.get(Students.class,2));
		System.out.println(s.get(Students.class,1));
		
		Transaction ts=s.beginTransaction();
		
				Courses cs=new Courses();
				cs.setCourses("CoreJava");
				cs.setId(1);
				cs.setCoursePrices(5000);
				
				Courses cs1=new Courses();
				cs1.setCourses("SpringBoot");
				cs1.setId(2);
				cs1.setCoursePrices(10000);
				
				Courses cs2=new Courses();
				cs2.setCourses("Hibernate");
				cs2.setId(3);
				cs2.setCoursePrices(2000);
				
				Set<Courses> set=new HashSet<>();
				 set.add(cs1);
				 set.add(cs2);
				 set.add(cs);
				 
				 Set<Courses> set1=new HashSet<>();
				 set1.add(cs1);
				 set1.add(cs2);
				
				 
		 
			 Students st=new Students();
				st.setName("Sujith");
				st.setRollNum(1);
				st.setSurname("Annavaram");
				
				st.setCourse(set);
				
				Students st1=new Students();
				st1.setName("Rakesh");
				st1.setRollNum(2);
				st1.setSurname("Mulla");
				
				st1.setCourse(set1);
				
				
				
				s.persist(st1);
				s.persist(st);
				
				
				
				ts.commit();
				s.close();
		 
		 

	}

}
