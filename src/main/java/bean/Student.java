package bean;

public class Student implements java.io.Serializable {
	
	private String no;
	private String name;
	private Integer entYear;
	private String classNum;
	private Boolean isAttend;
	private School school;
	
	public String getNo() {
		return no;
	}
	public String getName() {
		return name;
	}
	public Integer getEntYear() {
		return entYear;
	}
	public String getClassNum() {
		return classNum;
	}
	public boolean isAttend() {
		return isAttend;
	}
	public School getSchool() {
		return school;
	}
	public void setNo(String no) {
		this.no=no;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setEntYear(Integer entYear) {
		this.entYear=entYear;
	}
	public void setClassNum(String classNum) {
		this.classNum=classNum;
	}
	public void setAttend(boolean isAttend) {
		this.isAttend=isAttend;
	}
	public void setSchool(School school) {
		this.school=school;
	}
	
}