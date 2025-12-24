package model;

public class Student {
	
	private Integer id;
	private String name;
	private String course;
	private String dept;
	private Integer fees;
	private String city;
	private String college;
	
	public Student() {
		
	}
	
	public Student(int id, String name, String course, String dept, int fees, String city, String college) {
		super();
		this.id=id;
		this.name = name;
		this.course = course;
		this.dept = dept;
		this.fees = fees;
		this.city = city;
		this.college  = college;
		
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public Integer getFees() {
		return fees;
	}
	public void setFees(Integer fees) {
		this.fees = fees;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}

}
