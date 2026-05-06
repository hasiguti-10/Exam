package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;
//Daoを継承定型文スキップ
public class StudentDao extends Dao {
	/*//学生一覧をfindallで取得する
	public List<Student> findAll(School school) throws Exception {
		//学生一覧を取得してリストに入れるからのリスト作成
		List<Student> list=new ArrayList<>();
		
		//DB接続
		Connection con=getConnection();
		//学生番号順にテーブルを全部取得
		PreparedStatement st=con.prepareStatement(
				"select * from student where school_cd = ? order by no");
		st.setString(1, school.getCd());
		//SQL実行結果をrsにセットする
		ResultSet rs=st.executeQuery();
		//順番に値を入れてsにしてリストに追加
		while (rs.next()) {
			Student s=new Student();
			s.setNo(rs.getString("no"));
			s.setName(rs.getString("name"));
			s.setEntYear(rs.getInt("ent_year"));
			s.setClassNum(rs.getString("class_num"));
			s.setAttend(rs.getBoolean("is_attend"));
			list.add(s);
		}

		rs.close();
		st.close();
		con.close();
		
		return list;
	}*/
	//DBからとる場合は使う入学年度
	/*public List<Integer> getEntYearList(School school) throws Exception {
		List<Integer> list = new ArrayList<>();

		Connection con = getConnection();

		PreparedStatement st = con.prepareStatement(
			"select distinct ent_year from student where school_cd = ? order by ent_year"
		);
		st.setString(1, school.getCd());

		ResultSet rs = st.executeQuery();

		while (rs.next()) {
			list.add(rs.getInt("ent_year"));
		}

		rs.close();
		st.close();
		con.close();

		return list;
	}*/
	public Student get(String no) throws Exception {
		Student student = null;
		
		Connection con = getConnection();
		
		PreparedStatement st = con.prepareStatement(
				"select * from student where no = ?");
		st.setString(1, no);
		
		ResultSet rs = st.executeQuery();
		
		if(rs.next()) {
			student = new Student();
			student.setNo(rs.getString("no"));
			student.setName(rs.getString("name"));
			student.setEntYear(rs.getInt("ent_year"));
			student.setClassNum(rs.getString("class_num"));
			student.setAttend(rs.getBoolean("is_attend"));

			School school = new School();
			school.setCd(rs.getString("school_cd"));
			student.setSchool(school);
		}
		
		rs.close();
		st.close();
		con.close();

		return student;
	}
	//学校・入学年度・クラス・在学中かどうかで絞り込み 引数の数の違いでオーバーロードしてる
	public List<Student> filter(School school, int entYear,String classNum, boolean isAttend) throws Exception {
			List<Student> list = new ArrayList<>();
			
			Connection con = getConnection();
			//今回はif文がいるのでPreparedStatementでべた書きしない
			//sqlという変数に学校コードが同じかつ入学年度が一致するものを取得
			String sql = "select * from student where school_cd = ? and ent_year = ? and class_num = ?";
			//もしisAttendがTrueならという意味　あってたらsqlという変数に在学中の人だけにする処理を追加
			if (isAttend) {
				sql += " and is_attend = true";
			}
			sql += " order by no";
			//sql実行のための箱
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(1, school.getCd());
			st.setInt(2, entYear);
			st.setString(3, classNum);
			
			ResultSet rs = st.executeQuery();
			
			while (rs.next()) {
				Student s=new Student();
				s.setNo(rs.getString("no"));
				s.setName(rs.getString("name"));
				s.setEntYear(rs.getInt("ent_year"));
				s.setClassNum(rs.getString("class_num"));
				s.setAttend(rs.getBoolean("is_attend"));
				list.add(s);
			}
			
			rs.close();
			st.close();
			con.close();
			
			return list;
	}
	//学校・入学年度・在学中で絞り込み　クラスを選んでないときに使うやつ？
	public List<Student> filter(School school, int entYear,boolean isAttend) throws Exception {
		List<Student> list = new ArrayList<>();
		
		Connection con = getConnection();
	
		String sql = "select * from student where school_cd = ? and ent_year = ?";
		if (isAttend) {
			sql += " and is_attend = true";
		}
		sql += " order by no";

		PreparedStatement st = con.prepareStatement(sql);
		st.setString(1, school.getCd());
		st.setInt(2, entYear);
		
		ResultSet rs = st.executeQuery();
		
		while (rs.next()) {
			Student s=new Student();
			s.setNo(rs.getString("no"));
			s.setName(rs.getString("name"));
			s.setEntYear(rs.getInt("ent_year"));
			s.setClassNum(rs.getString("class_num"));
			s.setAttend(rs.getBoolean("is_attend"));
			list.add(s);
		}
		
		rs.close();
		st.close();
		con.close();
		
		return list;
	}
	//学校・在学中で絞り込むやつ。入学年度もクラスも選んでないときよう
	public List<Student> filter(School school,boolean isAttend) throws Exception {
		List<Student> list = new ArrayList<>();
		
		Connection con = getConnection();
		
		String sql = "select * from student where school_cd = ? ";
		if (isAttend) {
			sql += " and is_attend = true";
		}
		sql += " order by no";

		PreparedStatement st = con.prepareStatement(sql);
		st.setString(1, school.getCd());
		
		ResultSet rs = st.executeQuery();
		
		while (rs.next()) {
			Student s=new Student();
			s.setNo(rs.getString("no"));
			s.setName(rs.getString("name"));
			s.setEntYear(rs.getInt("ent_year"));
			s.setClassNum(rs.getString("class_num"));
			s.setAttend(rs.getBoolean("is_attend"));
			list.add(s);
		}
		
		rs.close();
		st.close();
		con.close();
		
		return list;
	}
	
	public boolean save(Student student) throws Exception {
		Connection con = getConnection();
		
		Student old = get(student.getNo());
		
		PreparedStatement st = null;
		
		//新規登録の機能　学生番号なかったら
		if (old == null) {
			st = con.prepareStatement(
					"insert into student(no, name, ent_year, class_num, is_attend, school_cd) values(?, ?, ?, ?, ?, ?)"
					);
			st.setString(1,student.getNo());
			st.setString(2,student.getName());
			st.setInt(3, student.getEntYear());
			st.setString(4, student.getClassNum());
			st.setBoolean(5, student.isAttend());
			st.setString(6,student.getSchool().getCd());
		//更新機能　学生番号がある場合
		}else {
			st = con.prepareStatement(
					"update student set name = ?, ent_year = ?, class_num = ?, is_attend = ?, school_cd = ? where no = ?"
					);
		
			st.setString(1, student.getName());
			st.setInt(2, student.getEntYear());
			st.setString(3, student.getClassNum());
			st.setBoolean(4, student.isAttend());
			st.setString(5, student.getSchool().getCd());
			st.setString(6, student.getNo());
		}
		
		int count = st.executeUpdate();
		
		st.close();
		con.close();
		
		return count > 0;
	}
	
}
