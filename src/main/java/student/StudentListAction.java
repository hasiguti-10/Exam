package student;

import java.util.List;

import bean.ClassNum;
import bean.School;
import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentListAction extends Action {
	
	public void execute(
	            HttpServletRequest request, HttpServletResponse response
	    ) throws Exception {
		
		HttpSession session = request.getSession();
		
		Teacher teacher = (Teacher)session.getAttribute("teacher");
		
		School school = teacher.getSchool_cd();
		//ログインしている人が所属している学校（school）を取り出す
		
		//JSPから送られてきた入学年度を取得(f1) f2はクラス f3はチェックボックス　チェックアリならTがナシならnull
		String f1 = request.getParameter("f1");//入学年度
		String f2 = request.getParameter("f2");//クラス
		String f3 = request.getParameter("f3");//在学中チェック
		//チェックボックスがONかどうかをTrueとfalseに変換している
		boolean isAttend = (f3 != null);

		StudentDao sDao = new StudentDao();
		List<Student> studentList;
		//f1がnullか空文字 かつ f2がnullか空文字 かつ f3がnullか空文字なら = つまり何も入力されていないならstudentListに全件取得を入れる
		if ((f1 == null || f1.isEmpty()) && (f2 == null || f2.isEmpty()) && f3 == null) {
			studentList = sDao.findAll(school);
		//f1が存在するかつf1が空じゃない かつ f2が入っていてからでもないなら = 入学年度とクラスがあるなら一番上のfilterを使う
		} else if (f1 != null && !f1.isEmpty() && f2 != null && !f2.isEmpty()) {
			studentList = sDao.filter(school, Integer.parseInt(f1), f2, isAttend);
		//今度はf1だけ使う = 入学年度だけ選ばれてる場合　２つ目のfilterで学校＋入学年度＋在学中で絞り込み
		} else if (f1 != null && !f1.isEmpty()) {
			studentList = sDao.filter(school, Integer.parseInt(f1), isAttend);
		//学校＋在学中だけで絞り込み
		} else {
			studentList = sDao.filter(school, isAttend);
		}
		//Daoを作ってClassNumDaoのオブジェクト作成クラス情報の取得
		ClassNumDao cDao = new ClassNumDao();
		//ClassNumDaoのfindAllでテーブルを全件取得
		List<ClassNum> classList = cDao.filter(school);
		//listの中身をstudentlistとclassListに入れてJSPに渡す
		request.setAttribute("studentList", studentList);
		request.setAttribute("classList", classList);
		//Jspに値を渡す"f1"が名前f1が値 ${f1}で使える}
		request.setAttribute("f1", f1);
		request.setAttribute("f2", f2);
		request.setAttribute("f3", f3);
		//forwardする

	        request.getRequestDispatcher("student_list.jsp").forward(request, response);
	    }
}
