package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.util.Util;

import model.Student;
import util.DBConnection;

public class StudentDAO {

	
	public List<Student> FetchAllStudent(){
		
		List<Student> ls = new ArrayList<Student>();
		
		 try {
			Connection conn =  DBConnection.getConnection();
			String q ="Select * from student;";
			
			PreparedStatement pr = conn.prepareStatement(q);
			
			ResultSet rs = pr.executeQuery();
			
			while(rs.next()) {
				
				ls.add(new Student(
						rs.getInt("s_id"),
						rs.getString("s_name"),
						rs.getString("s_course"),
						rs.getDouble("s_fees")
						));			
			}	
		 }
		 catch (SQLException e) {
			e.printStackTrace();
			return null;
		 }
			return ls;
	}
	
	public int InsertStudent(Student s) {
		
		try {
			Connection conn = DBConnection.getConnection();
			String g = "insert into student(s_name,s_course,s_fees)value('"+s.getsName()+"','"+s.getsCourse()+"','"+s.getsFees()+"')";
			PreparedStatement pr = conn.prepareStatement(g);
			
			int k=pr.executeUpdate();
			
			if(k>0) {
				System.out.println("Student Inserted");
				return k;
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return 0;
		
	}
public List<Student> SearchAllStudent(String str){
		
		List<Student> ls = new ArrayList<Student>();
		
		 try {
			Connection conn =  DBConnection.getConnection();
			String q ="Select * from student where s_name like '%"+str+"%' or s_course like '%"+str+"%' or s_fees like '%"+str+"%' ";
			
			PreparedStatement pr = conn.prepareStatement(q);
			
			ResultSet rs = pr.executeQuery();
			
			while(rs.next()) {
				
				ls.add(new Student(
						rs.getInt("s_id"),
						rs.getString("s_name"),
						rs.getString("s_course"),
						rs.getDouble("s_fees")
						));			
			}	
		 }
		 catch (SQLException e) {
			e.printStackTrace();
			return null;
		 }
			return ls;
	}

public int DeleteStudent(int id) {
	
	try {
		Connection conn = DBConnection.getConnection();
		String g = "delete from student where s_id = '"+id+"'";
		PreparedStatement pr = conn.prepareStatement(g);
		
		int k=pr.executeUpdate();
		
		if(k>0) {
			System.out.println(id +" student Deleted");
			return k;
		}
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	return 0;
	
}

public int updateStudent(Student s) {
	
	try {
		Connection conn = DBConnection.getConnection();
		String g = "update student set s_name='"+s.getsName()+"' ,s_course='"+s.getsCourse()+"',s_fees='"+s.getsFees()+"' where s_id='"+s.getsId()+"' ";
		PreparedStatement pr = conn.prepareStatement(g);
		
		int k=pr.executeUpdate();
		
		if(k>0) {
			System.out.println(s.getsId()+" student updated ");
			return k;
		}
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	return 0;
	
}

}
