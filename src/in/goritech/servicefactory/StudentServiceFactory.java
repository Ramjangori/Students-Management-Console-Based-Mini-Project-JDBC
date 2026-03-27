package in.goritech.servicefactory;

import in.goritech.service.RStudentService;
import in.goritech.service.StudentServiceImp;

// Connection = DriverManager.getConnection("url , username , password");
public class StudentServiceFactory {
     // make constructor to avoid object creation 
	 private StudentServiceFactory(){
		     
	 }
	 
	 private static RStudentService studentservice=null;
	 public static RStudentService getstudentService() {
		 // Singleton design pattern 
		 if(studentservice==null) {
			 studentservice = new StudentServiceImp();
		 }
		 return studentservice;
	 }
	 
	 
}
