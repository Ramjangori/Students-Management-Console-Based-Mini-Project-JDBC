package in.goritech.service;

import java.sql.SQLException;

import in.goritech.dto.Student;
import in.goritech.persistence.RStudentDao;
import in.goritech.persistence.StudentDaoImp;
import in.goritech.servicefactory.StudentServiceFactory;
import in.goritech.studentdaofactory.StudentDaoFactory;

public class StudentServiceImp implements RStudentService {

       RStudentDao  stddao;
	public String addStudent(String name, Integer age, String address) throws SQLException {
		 stddao = StudentDaoFactory.getstudentdao();
		return stddao.addStudent(name, age, address);
	}

	@Override
	public Student searchStudent(String name) throws SQLException {
		  stddao = StudentDaoFactory.getstudentdao();
//		 Student s = new Student();
//		 s.setName(name);
		return stddao.searchStudent(name);
	}

	@Override
	public int updateStudentName(String oldName , String newName,  int id) throws Exception {
		 stddao = StudentDaoFactory.getstudentdao();
		return stddao.updateStudentName(oldName, newName, id);
	}
	public int updateStudentAddress(String oldadd , String newadd,  int id) throws Exception {
		 stddao = StudentDaoFactory.getstudentdao();
		return stddao.updateStudentAddress(oldadd, newadd, id);
	}

	@Override
	public boolean deleteStudent(Integer sid) {
		stddao = StudentDaoFactory.getstudentdao();
		
		return stddao.deleteStudent(sid);
	}

}
