package com.sms.dao;
import com.sms.model.Student;

public interface StudentDao {
	void createStudent();
	Student[] viewAllStudents();
	Student viewStudent(int sno);
	void deleteStudent(int sno);
	void updateStudent(int sno);
	

}
