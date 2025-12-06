package com.hmi.jp.model;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Alesson;

public class AlessonDAO {

	private DataSource dataSource=null;
	private Connection con;
	private Statement stmt;
	public AlessonDAO(DataSource dataSource) {
		super();
		this.dataSource=dataSource;
	}

	//Retrieve all
		public List<Alesson> getallLessons(){
			List<Alesson> lessonList=new ArrayList<>();
			String sql="select * from lessons WHERE status = true;";
			try {
				 con=dataSource.getConnection();
				stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(sql);
				while(rs.next()) {
					Alesson lesson=new Alesson(
							rs.getInt("lesson_id"),
							rs.getString("lesson_name")
							);
					lessonList.add(lesson);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return lessonList;
		}

}
