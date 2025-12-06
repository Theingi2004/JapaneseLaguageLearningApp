package com.hmi.jp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Aaudio;

import jakarta.annotation.Resource;

public class AaudioDAO {
	@Resource(name="jdbc/japanlanguage")
	private final DataSource dataSource;
    private Statement stmt;
    private PreparedStatement pstmt;


	public AaudioDAO(DataSource dataSource) {
		super();
		this.dataSource=dataSource;
	}


	//Retrieve all audio
	public List<Aaudio> getallAudioes(){
		List<Aaudio> audioList=new ArrayList<>();
			try {
			String sql="select * from audioes WHERE status = true";
			Connection con=dataSource.getConnection();
			stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery(sql);
			while(rs.next()) {
				Aaudio audio=new Aaudio(
						rs.getInt("audio_id"),
						rs.getString("audiofile_path"),
						rs.getBoolean("status")
						);
				audioList.add(audio);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return audioList;
	}

	//find audio by id
	public Aaudio findAudiobyId(int id) {
	    Aaudio audio = null;
	    String sql = "SELECT * FROM audioes WHERE audio_id = ?";

	    try (Connection connection = dataSource.getConnection();
	         PreparedStatement stmt = connection.prepareStatement(sql)) {

	        stmt.setInt(1, id);
	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {
	            audio = new Aaudio(
	                rs.getInt("audio_id"),
	                rs.getString("audiofile_path")
	            );
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return audio;
	}

	//Add
	public boolean addAudio(Aaudio audio) {
		String sql="INSERT INTO AUDIOES(audio_id,audiofile_path,status) VALUES(?,?,?);";
		try {
			Connection con=dataSource.getConnection();
			pstmt=con.prepareStatement(sql);
			pstmt.setInt(1, audio.getAudio_id());
			pstmt.setString(2, audio.getAudiofile_path());
			pstmt.setBoolean(3, audio.isStatus());
			int status=pstmt.executeUpdate();
			return status>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;
	}

	//search

	public List<Aaudio> searchAudio(String file_path){

		String sql="SELECT * FROM audioes WHERE audiofile_path LIKE ? ";
		List<Aaudio> audioList=new ArrayList<>();
		try {
			Connection con=dataSource.getConnection();
			pstmt=con.prepareStatement(sql);
			pstmt.setString(1, "%"+file_path+"%");
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				Aaudio audio=new Aaudio(
						rs.getInt("audio_id"),
						rs.getString("audiofile_path")
						);
				audioList.add(audio);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return audioList;
	}


	//update audio
	public boolean updateAudio(Aaudio audio) {
		String sql="update audioes set audioFile_path=? where audio_id=?";
		try {
			Connection con=dataSource.getConnection();
			pstmt=con.prepareStatement(sql);
			pstmt.setString(1,audio.getAudiofile_path());
			pstmt.setInt(2,audio.getAudio_id());
			int status=pstmt.executeUpdate();
			return status>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;
	}

	//delete audio
		public boolean deleteAudio(int audioId) {
			 String sql = "UPDATE audioes SET status = false WHERE audio_id = ?;";
			 try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setInt(1, audioId);
				int status=pstmt.executeUpdate();
				System.out.println("status = "+status);
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;
		}
}


