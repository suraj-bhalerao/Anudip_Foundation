package collections.List.ArrayList;

public class Student {
	private Integer sId;
	private String sname;
	private String email;
	private Double totalMarks;
	private Integer age;

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(Integer sId, String sname, String email, Double totalMarks, Integer age) {
		super();
		this.sId = sId;
		this.sname = sname;
		this.email = email;
		this.totalMarks = totalMarks;
		this.age = age;
	}

	public Integer getsId() {
		return sId;
	}

	public void setsId(Integer sId) {
		this.sId = sId;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getTotalMarks() {
		return totalMarks;
	}

	public void setTotalMarks(Double totalMarks) {
		this.totalMarks = totalMarks;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "\nStudent_Id =" + sId + "\nStudent_Name =" + sname + "\nEmail =" + email + "\nTotalMarks =" + totalMarks
				+ "\nAge of Student =" + age
				+ "\n___________________________________________________\n";
	}
}
