package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;
import service.StudentService;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;


@WebServlet("/StudentController")
public class StudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	StudentService service = new StudentService();
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action=request.getParameter("action"); 
		switch(action) {
		
		case "list":
		List<Student> ls = service.getAllStudent();
		Gson gs = new Gson();	
		response.getWriter().write(gs.toJson(ls));
		break;
		}
	
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String action = request.getParameter("action");
		System.out.println(action);
		switch(action) {
		case "add":
			String sname,scourse;
			Double sfees;
			
			sname=request.getParameter("sname");
			scourse=request.getParameter("scourse");
			sfees=Double.parseDouble(request.getParameter("sfees"));
			
			int row= service.insertInStudnet(new Student(sname,scourse,sfees));
			
			if(row>0) {
				System.out.println("row >0");
				System.out.println("StudentController.doPost()");
				response.getWriter().write("{\"message\":\"Student added successfully\"}");
			}
			else {
				response.getWriter().write("{\"message\":\"Something went wrong\"}");

			}
			break;
			
		case "search":
			String str=request.getParameter("str");
			System.out.println(str); 
			List<Student> st=service.searchtAllStudent(str);
			Gson gs = new Gson();	  
			response.getWriter().write(gs.toJson(st));
			break;
			
		case "delete":
			System.out.println("Delete case  StudentController.doPost()");
            int id =Integer.parseInt(request.getParameter("id"));
			int r= service.deleteFromStudnet(id);
			
			if(r>0) {
				System.out.println("r>0");
				System.out.println("StudentController.doPost()");
				response.getWriter().write("{\"message\":\"Student Deleted \"}");
			}
			else {
				response.getWriter().write("{\"message\":\"Something went wrong during delete op\"}");

			}
			break;
			
			
		case "update":
		    int uid = Integer.parseInt(request.getParameter("sid"));
		    String usname = request.getParameter("sname");
		    String uscourse = request.getParameter("scourse");
		    double usfees = Double.parseDouble(request.getParameter("sfees"));
   
		    System.out.println(uid+ " "+usname+ " "+ uscourse+" "+usfees+" ");
		   
		    int updated = service.UpdateStudnet(new Student(uid, usname, uscourse, usfees));

		    if (updated > 0) {
		        response.getWriter().write("{\"message\":\"Student updated successfully\"}");
		    } else {
		        response.getWriter().write("{\"message\":\"Something went wrong during update op\"}");
		    }
		    break;	
		}
	}

}
