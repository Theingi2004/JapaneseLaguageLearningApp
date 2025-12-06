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

public class SongDAO {
    private DataSource dataSource;

    public SongDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Asong> getallSongs() {
        List<Asong> songs = new ArrayList<>();
        String sql = "SELECT s.song_id, s.song_name, a.audiofile_path " +
                     "FROM songs s JOIN audioes a ON s.audioes_id = a.audio_id";

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Asong song = new Asong();
                song.setSong_id(rs.getInt("song_id"));
                song.setSong_name(rs.getString("song_name"));
                song.setFile_path(rs.getString("audiofile_path"));
                songs.add(song);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return songs;
    }

    public Asong getAudioById(int id) {
        String sql = "SELECT s.song_id, s.song_name, a.audio_id, a.audiofile_path " +
                     "FROM songs s JOIN audioes a ON s.audioes_id = a.audio_id " +
                     "WHERE s.audioes_id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Asong song = new Asong();
                    song.setSong_id(rs.getInt("song_id"));
                    song.setSong_name(rs.getString("song_name"));
                    song.setAudio_id(rs.getInt("audio_id"));
                    song.setFile_path(rs.getString("audiofile_path"));
                    return song;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Asong> searchSong(String name) {
        List<Asong> songList = new ArrayList<>();
        String sql = "SELECT s.song_id, s.song_name, a.audiofile_path " +
                     "FROM songs s JOIN audioes a ON s.audioes_id = a.audio_id " +
                     "WHERE s.song_name LIKE ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + name + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Asong song = new Asong();
                    song.setSong_id(rs.getInt("song_id"));
                    song.setSong_name(rs.getString("song_name"));
                    song.setFile_path(rs.getString("audiofile_path"));
                    songList.add(song);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return songList;
    }
}