package test;

import java.util.ArrayList;
import java.util.List;

import bean.ClassNum;
import bean.School;
import bean.Subject;
import bean.Teacher;
import dao.ClassNumDao;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class TestListAction extends Action{
	

	public void execute(
            HttpServletRequest request, HttpServletResponse response
    ) throws Exception {
	
	HttpSession session = request.getSession();
	
	Teacher teacher = (Teacher)session.getAttribute("teacher");
	
	School school = teacher.getSchool_cd();
	
	String t1 = request.getParameter("t1");//入学年度
	String t2 = request.getParameter("t2");//クラス
	String t3 = request.getParameter("t3");//科目
	
	SubjectDao tDao = new SubjectDao();
	List<Subject> subjectList;
	
	boolean hasT1 = t1 != null && !t1.isEmpty();
	boolean hasT2 = t2 != null && !t2.isEmpty();
	boolean hasT3 = t3 != null && !t3.isEmpty();

	if (hasT1 && hasT2 && hasT3) {
	    subjectList = tDao.filter(school, Integer.parseInt(t1), t2, t3);
	} else {
	    request.setAttribute("error", "すべて選択してください");
	    subjectList = new ArrayList<>(); // 空にする
	}
	
	ClassNumDao cDao = new ClassNumDao();
	//ClassNumDaoのfindAllでテーブルを全件取得
	List<ClassNum> classList = cDao.filter(school);
	//listの中身をstudentlistとclassListに入れてJSPに渡す
	request.setAttribute("subjectList", subjectList);
	request.setAttribute("classList", classList);
	//Jspに値を渡す"f1"が名前f1が値 ${f1}で使える}
	request.setAttribute("t1", t1);
	request.setAttribute("t2", t2);
	request.setAttribute("t3", t3);
	//forwardする

        request.getRequestDispatcher("subject_list.jsp").forward(request, response);
    }
}