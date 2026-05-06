<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="/header.jsp" %>
<!-- 全体の大まかな囲いのdiv -->
<div>
	<!-- サイドバーのdiv -->
	<div><%@ include file="/sidebar.jsp" %></div>
	<!-- メインのdiv -->
	<div>
		<h2>学生管理</h2>
		
		<form action="<%= request.getContextPath() %>/student/StudentList.action" method="post">
			<label>入学年度</label>
			<!-- プルダウンメニュー f1,f2でサーバーに送信する action側であとでgetparameterでとると思う　いったん仮置き -->
			<select name="f1">
				<option value="">-------</option>
				<option value="2023" <c:if test="${f1 == '2023'}">selected</c:if>>2023</option>
				<option value="2024" <c:if test="${f1 == '2024'}">selected</c:if>>2024</option>
				<option value="2025" <c:if test="${f1 == '2025'}">selected</c:if>>2025</option>
			</select>
			<label>クラス</label>
			<select name="f2">
				<option value="">-------</option>
				<c:forEach var="c" items="${classList}">
					<option value="${c.class_num}" <c:if test="${f2 == c.class_num}">selected</c:if>>
						${c.class_num}
					</option>
				</c:forEach>
			</select>
			<!-- チェックボックス f3で送り チェックしたらtで送る -->
			<input type="checkbox" name="f3" value="t" <c:if test="${f3 != null}">checked</c:if>>
			<label>在学中</label>
			<!-- f1,f2,f3の値をactionへ -->
			<button type="submit">絞込み</button>
			
			<a href="<%= request.getContextPath() %>/student/StudentCreate.action">新規登録</a>
		</form>
		
		<!-- 件数を表示するdiv sizeでリストの件数取得-->
		<div>検索結果:${studentList.size()}件</div>
		
		<!-- 一覧表示のテーブル -->
		<!-- c:chooseはif else条件分岐を表す -->
		<c:choose>
			<c:when test="${studentList.size() > 0}">
				<table border="1">
					<tr>
						<th>入学年度</th>
						<th>学生番号</th>
						<th>氏名</th>
						<th>クラス</th>
						<th>在学中</th>
						<th></th>
					</tr>
					
					<c:forEach var="student" items="${studentList}">
						<tr>
							<td>${student.entYear}</td>
							<td>${student.no}</td>
							<td>${student.name}</td>
							<td>${student.classNum}</td>
							<td>
								<c:choose>
									<c:when test="${student.attend}">○</c:when>
									<c:otherwise>×</c:otherwise>
								</c:choose>
							</td>
							<td><a href="#">変更</a></td>
						</tr>
					</c:forEach>
				</table>
			</c:when>
			<c:otherwise><div>学生情報が存在しませんでした</div></c:otherwise>
		</c:choose>
	</div>
</div>

<%@ include file="/footer.jsp" %>