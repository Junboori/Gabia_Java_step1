package chapter06;

public class StudentInfo_06 {

	
	int studentID;
	private String studentName;
	int grade;
	String address;
	
	//생성자
	public StudentInfo_06() {
	//생성자 오버로딩(studentID,studentName,grade,address)
	}
	public int getStudentID() {
		return studentID;
	}
	public String getStudentName() {
		return studentName;
	}
	public int getGrade() {
		return grade;
	}
	public String getAddress() {
		return address;
	}
	public StudentInfo_06(int studentID, String studentName, int grade, String address){
		
		
		
		this.studentID = studentID;
		this.studentName = studentName;
		this.grade = grade;
		this.address = address;
	}
	public void setStudentID(int studentID) {
		this.studentID = studentID;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public void setGrade(int grade) {
		this.grade = grade;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
	//생성자 오버로딩(studentID,studentName,grade,address)
		
	}
