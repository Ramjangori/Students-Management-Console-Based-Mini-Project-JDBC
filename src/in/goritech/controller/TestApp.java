package in.goritech.controller;

import java.util.Scanner;

import in.goritech.dto.Student;
import in.goritech.service.RStudentService;
import in.goritech.servicefactory.StudentServiceFactory;

public class TestApp {
	public static void main(String[] args) throws Exception {

		RStudentService studentservice = StudentServiceFactory.getstudentService();

		Scanner sc = new Scanner(System.in);

		System.out.println("======================================");
		System.out.println("      STUDENT MANAGEMENT SYSTEM     ");
		System.out.println("======================================");

		System.out.println("\n👉 Select an Option:");
		System.out.println("1️ => Add Student Record");
		System.out.println("2️ => Delete Student Record");
		System.out.println("3️ => Update Student Record");
		System.out.println("4️ => Fetch Student Record");
		System.out.print("\nEnter Your Choice: ");

		int choice = sc.nextInt();
		sc.nextLine();

		switch (choice) {

		// Add Student
		case 1:
			System.out.println("\n------ Add New Student ------");
			System.out.print("Enter Student Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Age: ");
			int age = sc.nextInt();
			sc.nextLine();

			System.out.print("Enter Address: ");
			String address = sc.nextLine();

			try {
				String msg = studentservice.addStudent(name, age, address);
				if (msg.equalsIgnoreCase("sucess")) {
					System.out.println("\n✅ Record Inserted Successfully!");
				} else {
					System.out.println("\n❌ Record Insertion Failed!");
				}
			} catch (Exception e) {
				System.out.println("\n❌ Some Error Occurred. Enter valid information.");
			}
			break;

		//  Delete Student
		case 2:
			System.out.println("\n------ Delete Student ------");
			System.out.print("Enter Student ID: ");
			int sid = sc.nextInt();
			sc.nextLine();

			try {
				boolean status = studentservice.deleteStudent(sid);
				if (status) {
					System.out.println("\n Student with ID " + sid + " deleted successfully.");
				} else {
					System.err.println("\n Student ID not found.");
				}
			} catch (Exception e) {
				System.err.println("\n Some Problem Occurred. Try Again.");
			}
			break;

		//  Update Student
		case 3:
			System.out.println("\n------ Update Student ------");
			System.out.println("1️ => Update Name");
			System.out.println("2️ => Update Address");
			System.out.print("Choose Option: ");

			int update = sc.nextInt();
			sc.nextLine();

			if (update == 1) {
				System.out.println("\n--- Update Name ---");
				System.out.print("Enter Student ID: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Old Name: ");
				String oldName = sc.nextLine();

				System.out.print("Enter New Name: ");
				String newName = sc.nextLine();

				int status = studentservice.updateStudentName(oldName, newName, id);
				if (status > 0) {
					System.out.println("\n✅ Record Updated Successfully!");
				} else {
					System.out.println("\n❌ Error Occurred.");
				}

			} else if (update == 2) {
				System.out.println("\n--- Update Address ---");
				System.out.print("Enter Student ID: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Old Address: ");
				String oldaddress = sc.nextLine();

				System.out.print("Enter New Address: ");
				String newaddress = sc.nextLine();

				int status = studentservice.updateStudentAddress(oldaddress, newaddress, id);
				if (status > 0) {
					System.out.println("\n Record Updated Successfully!");
				} else {
					System.err.println("\n Error Occurred.");
				}

			} else {
				System.err.println("\n❌ Enter Valid Input.");
			}
			break;

		//Search Student
		case 4:
			System.out.println("\n------ Search Student ------");
			System.out.print("Enter Student Name: ");
			String sName = sc.nextLine();

			Student s = studentservice.searchStudent(sName);
			if (s != null) {
				System.out.println("\n🔍 Student Found:");
				System.out.println(s);
			} else {
				System.out.println("\n❌ Student Not Found!");
			}
			break;

		default:
			System.out.println("\n❌ Invalid Choice!");
		}

		System.out.println("\n======================================");
		System.out.println("        🙏 Thank You for Using        ");
		System.out.println("======================================");

	}
}