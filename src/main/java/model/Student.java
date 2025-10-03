package model;

public class Student {

	private int sId;
	private String sName;
	private String sCourse;
	private double sFees;
	public int getsId() {
		return sId;
	}
	public void setsId(int sId) {
		this.sId = sId;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public String getsCourse() {
		return sCourse;
	}
	public void setsCourse(String sCourse) {
		this.sCourse = sCourse;
	}
	public double getsFees() {
		return sFees;
	}
	public void setsFees(double sFees) {
		this.sFees = sFees;
	}
	public Student(int sId, String sName, String sCourse, double sFees) {
		super();
		this.sId = sId;
		this.sName = sName;
		this.sCourse = sCourse;
		this.sFees = sFees;
	}
	public Student(String sName, String sCourse, double sFees) {
		super();
		this.sName = sName;
		this.sCourse = sCourse;
		this.sFees = sFees;
	}
	public Student() {
		super();
	}
	
	
	
	
	
	
}
