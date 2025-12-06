package com.hmi.jp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Asong;

public class AsongDAO {
	private DataSource dataSource = null;
	private Statement stmt;
	private PreparedStatement pstmt;
	private Connection con;

	public AsongDAO(DataSource dataSource) {
		super();
		this.dataSource=dataSource;
	}

	//Add
		public boolean addSong(Asong song) {
			String sql="insert into songs(song_name,audioes_id,status) values(?,?,?)";
			try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setString(1, song.getSong_name());
				pstmt.setInt(2, song.getAudio_id());
				pstmt.setBoolean(3, song.isStatus());
				int status=pstmt.executeUpdate();
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;
		}

	//Retrieve all song
	public List<Asong> getallSongs(){
		List<Asong> songList=new ArrayList<>();
		String sql="select * from songs WHERE status = true;";
		try {
			 con=dataSource.getConnection();
			stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery(sql);
			while(rs.next()) {
				Asong song=new Asong(
						rs.getInt("song_id"),
						rs.getString("song_name"),
						rs.getInt("audioes_id")
						);
				songList.add(song);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return songList;
	}

	//find song by id
	public Asong findSongById(int songId) {
	    Asong song = null;
	    try (Connection conn = dataSource.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(
	             "SELECT s.song_id, s.song_name, s.audioes_id, a.file_path \r\n"
	             + "FROM songs s \r\n"
	             + "JOIN audioes a ON s.audioes_id = a.audio_id \r\n"
	             + "WHERE s.song_id = ?")) {
	        stmt.setInt(1, songId);
	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            int id = rs.getInt("song_id");
	            String name = rs.getString("song_name");
	            int audioId = rs.getInt("audio_id");
	            String filePath = rs.getString("file_path");

	            song = new Asong(id, name, audioId, filePath);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return song;
	}

	//update Song
	public boolean updateSong(Asong song) {
		String sql = "UPDATE songs SET song_name = ?, audioes_Id = ? WHERE song_id = ?";
		try {
			Connection con=dataSource.getConnection();
			pstmt=con.prepareStatement(sql);
			pstmt.setString(1, song.getSong_name());
			pstmt.setInt(2, song.getAudio_id());
			pstmt.setInt(3, song.getSong_id());
			int status=pstmt.executeUpdate();
			return status>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;
	}

	//delete song
	public boolean deleteSong(int song_id) {
		 String sql = "UPDATE songs SET status = false WHERE song_id = ?;";
		 		try {
					Connection con=dataSource.getConnection();
					pstmt=con.prepareStatement(sql);
					pstmt.setInt(1, song_id);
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

		public List<Asong> searchSong(String name){

			String sql = "SELECT * FROM songs WHERE song_name LIKE ? ";
			List<Asong> songList=new ArrayList<>();
			try {
				Connection con=dataSource.getConnection();
				PreparedStatement pstmt=con.prepareStatement(sql);
				pstmt.setString(1,"%"+name+"%");
//				pstmt.setInt(1, id);
				ResultSet rs=pstmt.executeQuery();
				while(rs.next()) {
					Asong song=new Asong(
							rs.getInt("song_id"),
							rs.getString("song_name"),
							rs.getInt("audioes_id"));
				songList.add(song);
				}

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return songList;
		}

}
