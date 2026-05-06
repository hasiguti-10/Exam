package student;

import java.util.List;

import bean.ClassNum;
import bean.School;
import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateAction extends Action {
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		//セッション取得
		HttpSession session = request.getSession();
		//teacherというログイン情報を取得　取り出したのはオブジェクト型だから使えるようにするためにキャストする(Teacher))
		Teacher teacher = (Teacher) session.getAttribute("teacher");
		//teacherが持ってる学校情報の取り出し
		School school = teacher.getSchool();
		//classNumDaoのインスタンスを作成
		ClassNumDao dao = new ClassNumDao();
		//学校に属するクラス一覧をDBから取ってきて、classListに入れる
		List<ClassNum> classList = dao.filter(school);
		//classListをJspで使うようにする。
		request.setAttribute("classList", classList);
		//student_create.jspにパス
		request.getRequestDispatcher("/student/student_create.jsp").forward(request, response);
	}
}