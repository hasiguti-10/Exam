<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:if test="${not empty sessionScope.teacher}">
	<div class="sidber">
		<nav>
			<ul>
				<li><a href="<%= request.getContextPath() %>/menu/Menu.action">メニュー</a></li>
				<li><a href="<%= request.getContextPath() %>/student/StudentList.action">学生管理</a></li>
				<li><label>成績管理</label></li>
				<ul>
					<li><a href="#">成績登録</a></li>
					<li><a href="#">成績参照</a></li>
				</ul>
				<li><a href="#">科目管理</a></li>
			</ul>
		</nav>
	</div>
</c:if>
