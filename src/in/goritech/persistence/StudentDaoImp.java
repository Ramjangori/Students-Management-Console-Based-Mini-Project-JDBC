package in.goritech.persistence;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.goritech.dto.Student;
import in.goritech.studentdaofactory.StudentDaoFactory;

public class StudentDaoImp implements RStudentDao {

	@Override
	public String addStudent(String name, Integer age, String address) throws SQLException {

		Connection conn = DBConnection.getConnection();
		String insert = "INSERT INTO Students(name, age, address) VALUES (?, ?, ?)";
		PreparedStatement pmt = conn.prepareStatement(insert);
		pmt.setString(1, name);
		pmt.setInt(2, age);
		pmt.setString(3, address);
		int result = pmt.executeUpdate();
		conn.close();
		if (result > 0) {
			return "Sucess";
		} else {
			return "failed";
		}

	}

	@Override
	public Student searchStudent(String name) throws SQLException {
		Connection conn = DBConnection.getConnection();
		String query = "select * from students where name =?";
		PreparedStatement pmt = conn.prepareStatement(query);
		pmt.setString(1, name);
		ResultSet r = pmt.executeQuery();
		Student s = new Student();
		if (r.next()) {
			s.setSid(r.getInt(1));
			s.setName(r.getString(2));
			s.setAge(r.getInt(3));
			s.setAddress(r.getString(4));
			return s;
		}

		return null;
	}

	@Override
	public int updateStudentName(String oldName, String newName, int id) throws Exception {
		Connection conn = DBConnection.getConnection();
		String query = "update Students set name = ? where sid=?";
		PreparedStatement pmt = conn.prepareStatement(query);
		pmt.setString(1, newName);
		pmt.setInt(2, id);
		int result = pmt.executeUpdate();
		return result;
	}

	public int updateStudentAddress(String oldadd, String newadd, int id) throws Exception {
		Connection conn = DBConnection.getConnection();
		String query = "update Students set address = ? where sid=?";
		PreparedStatement pmt = conn.prepareStatement(query);
		pmt.setString(1, newadd);
		pmt.setInt(2, id);
		int result = pmt.executeUpdate();
		return result;
	}

	@Override
	public boolean deleteStudent(Integer sid) {
		try {
			String query = "delete from Students where sid = ?";
			Connection conn = DBConnection.getConnection();
			PreparedStatement pmt = conn.prepareStatement(query);
			pmt.setInt(1, sid);
			int result = pmt.executeUpdate();
			return (result == 1) ? true : false;
		} catch (Exception e) {
			System.out.println("Error Occure in DB  Layer");
		}
		return false;

	}

}
