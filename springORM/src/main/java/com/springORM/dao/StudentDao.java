package com.springORM.dao;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.springORM.entities.Student;


public class StudentDao {

	
	private HibernateTemplate template;
	
	 @Transactional
	public int insert(Student student) {
		Integer i=(Integer)this.template.save(student);
		
		return i;
	}
	 
	 public Student getStudent(int id) {
		 Student student=this.template.get(Student.class,id);
		return student;
		 
	 }
	 
	 public List<Student> getAllStudent() {
		 List<Student> list=this.template.loadAll(Student.class);
		 return list;
		 
	 }
	 
	 
	 @Transactional
	 public void deleteStudent(int id) {
		 Student student=this.template.get(Student.class,id);
		 template.delete(student);
	 }
	 
	 @Transactional
	 public void updateStudent(Student student) {
		  this.template.update(student);
	 }
	 
	public HibernateTemplate getTemplate() {
		return template;
	}
	public void setTemplate(HibernateTemplate template) {
		this.template = template;
	}
	public StudentDao(HibernateTemplate template) {
		super();
		this.template = template;
	}
	public StudentDao() {
		super();
		// TODO Auto-generated constructor stub
	}
}
