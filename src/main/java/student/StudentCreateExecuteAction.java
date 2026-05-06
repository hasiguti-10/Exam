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

public class StudentCreateExecuteAction extends Action {
	public void execute(HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session = request.getSession();
		Teacher teacher = (Teacher) session.getAttribute("teacher");
		School school = teacher.getSchool();
		
		String entYearS = request.getParameter("ent_year");
		String no = request.getParameter("no");
		String name = request.getParameter("name");
		String classNum = request.getParameter("class_num");
		
		if (entYearS == null || entYearS.isEmpty()) {
			ClassNumDao cDao = new ClassNumDao();
			List<ClassNum> classList = cDao.filter(school);
			
			request.setAttribute("error", "入学年度を選択してください");
			request.setAttribute("no", no);
			request.setAttribute("name", name);
			request.setAttribute("class_num", classNum);
			request.setAttribute("classList", classList);
			
			request.getRequestDispatcher("/student/student_create.jsp").forward(request, response);
			
			return;
		}
		StudentDao dao = new StudentDao();
		Student old = dao.get(no);

		if (old != null) {
			ClassNumDao cDao = new ClassNumDao();
			List<ClassNum> classList = cDao.filter(school);

			request.setAttribute("error", "学生番号が重複しています");
			request.setAttribute("no", no);
			request.setAttribute("name", name);
			request.setAttribute("class_num", classNum);
			request.setAttribute("classList", classList);

			request.getRequestDispatcher("/student/student_create.jsp").forward(request, response);
			return;
		}
		Student student = new Student();
		student.setNo(no);
		student.setName(name);
		student.setEntYear(Integer.parseInt(entYearS));
		student.setClassNum(classNum);
		student.setAttend(true);
		student.setSchool(school);
		
		dao.save(student);
		
		request.getRequestDispatcher("/student/student_create_done.jsp").forward(request, response);
	}
}