package com.hmi.jp.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import com.hmi.jp.entity.CharEntity;

import jakarta.annotation.Resource;

public class CharDAO {
	@Resource(name="jdbc/japanlanguage")
		private DataSource dataSource;
	    private Statement stmt;
	    private Connection con;
		private CharEntity character;


		public CharDAO(DataSource dataSource) {
			super();
			this.dataSource = dataSource;
		}

	   public CharEntity getAudiobyRomaji(String romaji) {
		   CharEntity character=null;
		   String sql = "SELECT h.hiragana_id, h.japan, h.romaji, a.audiofile_path " +
                   		"FROM hiragana h " +
                   		"JOIN audioes a ON h.audioh_id = a.audio_id " +
                   		"WHERE h.romaji = ?";
		   try {
			con=dataSource.getConnection();
			PreparedStatement pstmt=con.prepareStatement(sql);
			pstmt.setString(1, romaji);
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				character=new CharEntity(
						rs.getInt("hiragana_id"),
						rs.getString("japan"),
						rs.getString("romaji"),
						rs.getString("audiofile_path"));
			}
			System.out.println("character = "+character);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   return character;
	   }
}
