package login_logout;

import bean.Teacher;
import dao.TeacherDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class LoginExecuteAction extends Action {
	public void execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {

		HttpSession session=request.getSession();

		String id=request.getParameter("id");
		String password=request.getParameter("password");

		TeacherDao dao=new TeacherDao();
		Teacher teacher=dao.login(id, password);
		
		if (teacher!=null) {
			session.setAttribute("teacher", teacher);
			response.sendRedirect("/scoremanager/menu/Menu.action");
            return;
		} else {
			 request.setAttribute("error", "IDまたはパスワードが間違っています");
			 request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}
}
