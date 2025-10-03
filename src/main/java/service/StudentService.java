package service;

import java.util.List;

import dao.StudentDAO;
import model.Student;

public class StudentService {
	
	StudentDAO dao = new StudentDAO();
	
	public List<Student>getAllStudent(){
	  
		 return dao.FetchAllStudent();
	}
	
	public int insertInStudnet(Student s) {
		System.out.println("Service insert student");
		return dao.InsertStudent(s);	
	}
	
	public List<Student> searchtAllStudent(String s){
		  
		 return dao.SearchAllStudent(s);
	}
	
	public int deleteFromStudnet(int s) {
		System.out.println("Service delete student");
		return dao.DeleteStudent(s);	
	}
	
	public int UpdateStudnet(Student s) {
		System.out.println("Service delete student");
		return dao.updateStudent(s);	
	}
	
}
