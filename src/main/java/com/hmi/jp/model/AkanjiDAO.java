package com.hmi.jp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Akanji;

import jakarta.annotation.Resource;

public class AkanjiDAO {
@Resource(name="jdbc/japanlanguage")
	private final DataSource dataSource;
	private Statement stmt;
	private PreparedStatement pstmt;
	private Connection con;

	public AkanjiDAO(DataSource dataSource) {
		super();
		this.dataSource=dataSource;
	}

	//Retrieve all
		public List<Akanji> getallKanjies(){
			List<Akanji> kanjiList=new ArrayList<>();
			String sql="select * from kanjies WHERE status = true;";
			try {
				 con=dataSource.getConnection();
				stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(sql);
				while(rs.next()) {
					Akanji kanji=new Akanji(
							rs.getInt("kanji_id"),
							rs.getInt("lessonk_id"),
							rs.getString("romaji"),
							rs.getString("konyomi"),
							rs.getString("kanjiCharacter"),
							rs.getInt("audiok_id")
							);
					kanjiList.add(kanji);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return kanjiList;
		}


		//Add
			public boolean addKanji(Akanji kanji) {
				String sql="insert into kanjies(kanji_id, lessonk_id, romaji, konyomi, audiok_id, kanjiCharacter, status) values(?,?,?,?,?,?,?);";
				try {
					Connection con=dataSource.getConnection();
					pstmt=con.prepareStatement(sql);
					pstmt.setInt(1, kanji.getId());
					pstmt.setInt(2, kanji.getLesson_id());
					pstmt.setString(3, kanji.getRomaji());
					pstmt.setString(4, kanji.getKonyomi());
					pstmt.setInt(5, kanji.getAudio_id());
					pstmt.setString(6, kanji.getKanji_char());
					pstmt.setBoolean(7, kanji.isStatus());
					int status=pstmt.executeUpdate();
					return status>0;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				return false;
			}

	//delete
		public boolean deleteKanji(int id) {
			 String sql = "UPDATE kanjies SET status = false WHERE kanji_id = ?;";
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

			public List<Akanji> searchKanji(String romaji){

				String sql = "SELECT * FROM kanjies WHERE romaji LIKE ? ";
				List<Akanji> kanjiList=new ArrayList<>();
				try {
					Connection con=dataSource.getConnection();
					PreparedStatement pstmt=con.prepareStatement(sql);
					pstmt.setString(1,"%"+romaji+"%");
					ResultSet rs=pstmt.executeQuery();
					while(rs.next()) {
						Akanji kanji=new Akanji(
								rs.getInt("kanji_id"),
								rs.getInt("lessonk_id"),
								rs.getString("romaji"),
								rs.getString("konyomi"),
								rs.getString("kanjiCharacter"),
								rs.getInt("audiok_id")
								);


					kanjiList.add(kanji);
					}

				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return kanjiList;
			}

		//update Song
		public boolean updateKanji(Akanji kanji) {
			String sql = "UPDATE kanjies SET romaji = ?, konyomi = ?, kanjiCharacter = ?, lessonk_id=?, audiok_id = ? WHERE kanji_id = ?";
			try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setString(1, kanji.getRomaji());
				pstmt.setString(2, kanji.getKonyomi());
				pstmt.setString(3, kanji.getKanji_char());
				pstmt.setInt(4, kanji.getLesson_id());
				pstmt.setInt(5, kanji.getAudio_id());
				pstmt.setInt(6, kanji.getId());
				int status=pstmt.executeUpdate();
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;




		}

}
