package com.hmi.jp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Avoca;

import jakarta.annotation.Resource;

public class AvocaDAO {
@Resource(name="jdbc/japanlanguage")
private DataSource dataSource;
private Statement stmt;
private PreparedStatement pstmt;
private Connection con;

public AvocaDAO(DataSource dataSource) {
	super();
	this.dataSource=dataSource;
}
//Retrieve all
		public List<Avoca> getallVocas(){
			List<Avoca> vocaList=new ArrayList<>();
			String sql="select * from vocalbularies WHERE status = true;";
			try {
				 con=dataSource.getConnection();
				stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(sql);
				while(rs.next()) {
					Avoca voca=new Avoca(
							rs.getInt("vocal_id"),
							rs.getInt("lessonv_id"),
							rs.getString("romaji"),
							rs.getString("meaning"),
							rs.getString("japan"),
							rs.getInt("audiov_id"),
							rs.getInt("image_id")
							);
					vocaList.add(voca);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return vocaList;
		}
		//Add
		public boolean addVoca(Avoca voca) {
			String sql="insert into vocalbularies(lessonv_id, romaji, meaning, audiov_id, japan, image_id, status) values(?,?,?,?,?,?,?);";
			try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setInt(1, voca.getLesson_id());
				pstmt.setString(2, voca.getRomaji());
				pstmt.setString(3, voca.getMeaning());
				pstmt.setInt(4, voca.getAudio_id());
				pstmt.setString(5, voca.getJapan());
				pstmt.setBoolean(7, voca.getStatus());
				pstmt.setInt(6, voca.getImage_id());
				int status=pstmt.executeUpdate();
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;
		}

//delete
	public boolean deleteVoca(int id) {
		 String sql = "UPDATE vocalbularies SET status = false WHERE vocal_id = ?;";
		 		try {
					Connection con=dataSource.getConnection();
					pstmt=con.prepareStatement(sql);
					pstmt.setInt(1, id);
					int status=pstmt.executeUpdate();
					System.out.println("status = "+status);
					return status>0;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				return false;
			}
	//search

		public List<Avoca> searchVoca(String meaning){

			String sql = "SELECT * FROM vocalbularies WHERE meaning LIKE ? ";
			List<Avoca> vocaList=new ArrayList<>();
			try {
				Connection con=dataSource.getConnection();
				PreparedStatement pstmt=con.prepareStatement(sql);
				pstmt.setString(1,"%"+meaning+"%");
				ResultSet rs=pstmt.executeQuery();
				while(rs.next()) {
					Avoca voca=new Avoca(
							rs.getInt("vocal_id"),
							rs.getInt("lessonv_id"),
							rs.getString("romaji"),
							rs.getString("meaning"),
							rs.getString("japan"),
							rs.getInt("audiov_id"),
							rs.getInt("image_id")
							);


				vocaList.add(voca);
				}

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return vocaList;
		}

	//update
	public boolean updateVoca(Avoca voca) {
		String sql = "UPDATE vocalbularies SET romaji = ?, meaning = ?, japan = ?, lessonv_id=?, audiov_id = ?, image_id = ? WHERE vocal_id = ?";
		try {
			Connection con=dataSource.getConnection();
			pstmt=con.prepareStatement(sql);
			pstmt.setString(1, voca.getRomaji());
			pstmt.setString(2, voca.getMeaning());
			pstmt.setString(3, voca.getJapan());
			pstmt.setInt(4, voca.getLesson_id());
			pstmt.setInt(5,voca.getAudio_id());
			pstmt.setInt(6, voca.getImage_id());
			pstmt.setInt(7,voca.getId());
			int status=pstmt.executeUpdate();
			return status>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;




	}


}
