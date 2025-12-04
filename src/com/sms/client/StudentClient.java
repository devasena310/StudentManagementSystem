package com.sms.client;

import java.util.Scanner;

import com.sms.dao.impl.StudentDaoImpl;
import com.sms.model.Student;
public class StudentClient {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDaoImpl daoImpl = new StudentDaoImpl();
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("=========================================");
			System.out.println("           1)AddStudent                  ");
			System.out.println("           2)ViewAllStudents                  ");
			System.out.println("           3)viewStudent             ");
			System.out.println("           4)updateStudent                 ");
			System.out.println("           5)DeleteStudent               ");
			System.out.println("           6)Exit                  ");

			System.out.println("=========================================");
			System.out.println("Enter the Choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				daoImpl.createStudent();
				break;
			case 2:
				Student[] viewAllStudents = daoImpl.viewAllStudents();
				if (viewAllStudents != null) {
					for (Student s : viewAllStudents) {
						if (s != null)
							System.out.println(s.getSno() + "\t" + s.getSname() + "\t" + s.getSadd());

					}
				} // end of if
				else
					System.out.println("Record is not exist");
				break;
			case 3:
				System.out.println("Enter Student Number");
				Student st = daoImpl.viewStudent(sc.nextInt());
				if (st != null)
					System.out.println(st.getSno() + "\t" + st.getSname() + "\t" + st.getSadd());
				else
					System.out.println("Given Record is not Exist");
				break;
			case 4:
				break;
			case 5:
				System.out.println("Enter Student Number");
				daoImpl.deleteStudent(sc.nextInt());
				break;
			case 6:
				System.out.println("Thx for Using This App!");
				System.exit(0);
			default:
				System.out.println("Choose 1 to 6 between");

			}

		} // end of while
	}

	

}
