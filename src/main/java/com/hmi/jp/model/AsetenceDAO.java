package com.hmi.jp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Asetence;

import jakarta.annotation.Resource;

public class AsetenceDAO {
@Resource(name="jdbc/japanlanguage")
private final DataSource dataSource;
private Statement stmt;
private PreparedStatement pstmt;
private Connection con;

public AsetenceDAO(DataSource dataSource) {
	super();
	this.dataSource=dataSource;
}
//Retrieve all
		public List<Asetence> getallSetences(){
			List<Asetence> setenceList=new ArrayList<>();
			String sql="select * from sentences WHERE status = true;";
			try {
				 con=dataSource.getConnection();
				stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(sql);
				while(rs.next()) {
					Asetence setence=new Asetence(
							rs.getInt("sentense_id"),
							rs.getInt("lessonse_id"),
							rs.getString("romaji"),
							rs.getString("meaning"),
							rs.getString("japan"),
							rs.getInt("audiose_id")
							);
					setenceList.add(setence);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return setenceList;
		}
		//Add
		public boolean addSetence(Asetence setence) {
			String sql="insert into sentences(lessonse_id, romaji, meaning, audiose_id, japan, status) values(?,?,?,?,?,?);";
			try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setInt(1, setence.getLesson_id());
				pstmt.setString(2, setence.getRomaji());
				pstmt.setString(3, setence.getMeaning());
				pstmt.setInt(4, setence.getAudio_id());
				pstmt.setString(5, setence.getJapan());
				pstmt.setBoolean(6, setence.getStatus());
				int status=pstmt.executeUpdate();
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;
		}

//delete
	public boolean deleteSentense(int id) {
		 String sql = "UPDATE sentences SET status = false WHERE sentense_id = ?;";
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

		public List<Asetence> searchSetence(String meaning){

			String sql = "SELECT * FROM sentences WHERE meaning LIKE ? ";
			List<Asetence> setenceList=new ArrayList<>();
			try {
				Connection con=dataSource.getConnection();
				PreparedStatement pstmt=con.prepareStatement(sql);
				pstmt.setString(1,"%"+meaning+"%");
				ResultSet rs=pstmt.executeQuery();
				while(rs.next()) {
					Asetence setence=new Asetence(
							rs.getInt("sentense_id"),
							rs.getInt("lessonse_id"),
							rs.getString("romaji"),
							rs.getString("meaning"),
							rs.getString("japan"),
							rs.getInt("audiose_id")
							);


				setenceList.add(setence);
				}

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return setenceList;
		}

	//update
	public boolean updateSetence(Asetence setence) {
		String sql = "UPDATE sentences SET romaji = ?, meaning = ?, japan = ?, lessonse_id=?, audiose_id = ? WHERE sentense_id = ?";
		try {
			Connection con=dataSource.getConnection();
			pstmt=con.prepareStatement(sql);
			pstmt.setString(1, setence.getRomaji());
			pstmt.setString(2, setence.getMeaning());
			pstmt.setString(3, setence.getJapan());
			pstmt.setInt(4, setence.getLesson_id());
			pstmt.setInt(5,setence.getAudio_id());
			pstmt.setInt(6,setence.getId());
			int status=pstmt.executeUpdate();
			return status>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;




	}


}
