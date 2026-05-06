package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.ClassNum;
import bean.School;

//Daoを継承定型文スキップ
public class ClassNumDao extends Dao {
	//学生一覧をfindallで取得する
	public List<ClassNum> filter(School school) throws Exception {
		//学生一覧を取得してリストに入れるからのリスト作成
		List<ClassNum> list=new ArrayList<>();
		
		//DB接続
		Connection con=getConnection();
		//class_numテーブルの全データを(tes,101みたいな)クラス番号順に取得する
		PreparedStatement st=con.prepareStatement(
				"select * from class_num where school_cd = ? order by class_num");
		st.setString(1, school.getCd());
		//SQL実行結果をrsにセットする
		ResultSet rs=st.executeQuery();
		//順番に値を入れてsにしてリストに追加
		while (rs.next()) {
			//１行分のデータをClass_numからとってcに入れる
			ClassNum c = new ClassNum();

			c.setClass_num(rs.getString("class_num"));
			//Schoolはデータを二つ持つSchool型だからSchoolオブジェクトという箱が必要
			School s = new School();
			//schoolに学校コードを入れて
			s.setCd(rs.getString("school_cd"));
			//cに入れる
			c.setSchool(s);
			list.add(c);
		}
		
		rs.close();
		st.close();
		con.close();
		
		return list;
	}
}
