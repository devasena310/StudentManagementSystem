package com.sms.dao.impl;

import java.util.Scanner;

import com.sms.dao.StudentDao;
import com.sms.model.Student;

public class StudentDaoImpl implements StudentDao {
	private Scanner sc = new Scanner(System.in);
	Student[] addStudents = null;

	@Override
	public void createStudent() {
		// TODO Auto-generated method stub

		addStudents = new Student[3];
		for (int i = 0; i < 3; ++i) {
			System.out.println("Enter Student Number");
			int sno = sc.nextInt();
			System.out.println("Enter Student Name");
			String sname = sc.next();
			System.out.println("Enter Student Address");
			String sadd = sc.next();
			Student st = new Student(sno, sname, sadd);
			addStudents[i] = st;
			System.out.println("Student Record added Success Fully");
		}

	}

	@Override
	public Student[] viewAllStudents() {
		// TODO Auto-generated method stub
		return addStudents;
	}

	@Override
	public Student viewStudent(int sno) {
		// TODO Auto-generated method stub
		if (addStudents != null)
			for (Student s : addStudents) {
				if (s != null)
					if (s.getSno() == sno) {

						return s;
					}
			}
		return null;
	}

	@Override
	public void deleteStudent(int sno) {
		// TODO Auto-generated method stub
		boolean isFound = false;

		if (addStudents != null) {
			for (int i = 0; i < addStudents.length; i++) {

				if (addStudents[i] != null && addStudents[i].getSno() == sno) {
					addStudents[i] = null;
					System.out.println("Record deleted successfully");
					isFound = true;
					break; // stop loop once record is found
				}
			}

			if (!isFound) {
				System.out.println("Given record does not exist");
			}

		} else {
			System.out.println("Records do not exist");
		}

	}

	@Override
	public void updateStudent(int sno) {
		// TODO Auto-generated method stub

	}

}
