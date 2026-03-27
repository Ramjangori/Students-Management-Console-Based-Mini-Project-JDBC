package in.goritech.service;

import java.sql.SQLException;

import in.goritech.dto.Student;

public interface RStudentService {
	 // operation to be implemented 
		public String addStudent(String name , Integer age , String address) throws Exception;
		public Student searchStudent(String name) throws SQLException;
		public int  updateStudentName(String oldName , String newName, int id) throws Exception;
		public int  updateStudentAddress(String oldName , String newName, int id) throws Exception;
		
		public boolean deleteStudent(Integer sid);
}
