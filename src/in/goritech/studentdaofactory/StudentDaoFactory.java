package in.goritech.studentdaofactory;

import in.goritech.persistence.RStudentDao;
import in.goritech.persistence.StudentDaoImp;
import in.goritech.service.RStudentService;
import in.goritech.service.StudentServiceImp;

public class StudentDaoFactory {
	   // make constructor to avoid object creation 
		 private StudentDaoFactory(){
			     
		 }
		 
		 private static RStudentDao studentdao=null;
		 public static RStudentDao getstudentdao() {
			 // Singleton design pattern 
			 if(studentdao==null) {
				 studentdao = new StudentDaoImp();
			 }
			 return studentdao;
		 }
}
