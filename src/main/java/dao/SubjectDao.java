package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Subject;

//Daoを継承定型文スキップ
public class SubjectDao extends Dao {
	//科目一覧をfillterで取得する
	public Subject get(String cd, School school) throws Exception{
		Subject subject = null;
		
		Connection con = getConnection();
		
		PreparedStatement st = con.prepareStatement("select * from subject where cd = ? and school_cd = ? ");
		
		st.setString(1, cd);
		st.setString(2, school.getCd());
		
		ResultSet rs = st.executeQuery();
		
		if (rs.next()) {
			subject = new Subject();
			subject.setCd(rs.getString("cd"));
			subject.setName(rs.getString("name"));
			
			School s = new School();
			s.setCd(rs.getString("school_cd"));
			subject.setSchool(s);
		}
		
		rs.close();
		st.close();
		con.close();
		
		return subject;
	}
	
	public List<Subject> filter(School school) throws Exception {
		//科目一覧を取得してリストに入れるからのリスト作成
		List<Subject> subList=new ArrayList<>();
		
		//DB接続
		Connection con=getConnection();
		//class_numテーブルの全データを(tes,101みたいな)クラス番号順に取得する
		PreparedStatement st=con.prepareStatement(
				"select * from subject where school_cd = ? ");
		st.setString(1, school.getCd());
		//SQL実行結果をrsにセットする
		ResultSet rs=st.executeQuery();
		//順番に値を入れてsにしてリストに追加
		while (rs.next()) {
			//１行分のデータをClass_numからとってcに入れる
			Subject sub = new Subject();

			sub.setCd(rs.getString("cd"));
			sub.setName(rs.getString("name"));
			//Schoolはデータを二つ持つSchool型だからSchoolオブジェクトという箱が必要
			School s = new School();
			//schoolに学校コードを入れて
			s.setCd(rs.getString("school_cd"));
			//cに入れる
			sub.setSchool(s);
			subList.add(sub);
		}
		
		rs.close();
		st.close();
		con.close();
		
		return subList;
	}
	public boolean save(Subject subject) throws Exception {
		Connection con = getConnection();
		
		Subject old = get(subject.getCd(),subject.getSchool());
		
		PreparedStatement st = null;
		
		//新規登録の機能　学生番号なかったら
		if (old == null) {
			st = con.prepareStatement(
					"insert into subject(school_cd,cd,name) values(?, ?, ?)"
					);
			st.setString(1,subject.getSchool().getCd());
			st.setString(2,subject.getCd());
			st.setString(3,subject.getName());
		//更新機能　学生番号がある場合
		}else {
			st = con.prepareStatement(
					"update subject set name = ? where school_cd = ? and cd = ?"
					);
			st.setString(1,subject.getName());
			st.setString(2,subject.getSchool().getCd());
			st.setString(3,subject.getCd());
		}
		
		int count = st.executeUpdate();
		
		st.close();
		con.close();
		
		return count > 0;
	}
	public boolean delete(Subject subject) throws Exception {
		Connection con = getConnection();
		
		PreparedStatement st = con.prepareStatement(
				"delete from subject where school_cd = ? and cd = ?");
		st.setString(1, subject.getSchool().getCd());
		st.setString(2, subject.getCd());
		
		int count = st.executeUpdate();
		
		st.close();
		con.close();
		
		return count > 0;
	}
}
