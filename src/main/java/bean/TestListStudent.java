package bean;

public class TestListStudent implements java.io.Serializable {
	
	private String subjectName;
	private String subjectCd;
	private Integer num;
	private Integer point;
	
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName=subjectName;
	}
	public String getSubjectCd() {
		return subjectCd;
	}
	public void setSubjectCd(String subjectCd) {
		this.subjectCd=subjectCd;
	}
	public Integer getNum() {
		return num;
	}
	public void setNum(Integer num) {
		this.num=num;
	}
	public Integer getPoint() {
		return point;
	}
	public void setPoint(Integer point) {
		this.point=point;
	}

}
