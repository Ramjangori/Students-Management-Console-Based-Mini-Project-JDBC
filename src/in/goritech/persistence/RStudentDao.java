package in.goritech.persistence;

import java.sql.SQLException;

import in.goritech.dto.Student;

public interface RStudentDao {
  // operation to be implemented 
	public String addStudent(String name , Integer age , String address) throws SQLException;
	public Student searchStudent(String name) throws SQLException;
	public int  updateStudentName(String oldName , String newName, int id) throws Exception;
	public int  updateStudentAddress(String oldName , String newName, int id) throws Exception;
	public boolean deleteStudent(Integer sid);
}
