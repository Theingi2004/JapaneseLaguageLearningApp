package com.hmi.jp.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Asong;
import com.hmi.jp.model.SongDAO;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/song")
public class SongController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Resource(name = "jdbc/japanlanguage")
    private DataSource dataSource;

    private SongDAO songDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        songDAO = new SongDAO(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        Integer id = Integer.parseInt(req.getParameter("id"));

//        if (id != null && !id.isEmpty()) {
//            streamAudio(id, resp);
//        } else {
//            showSongList(req, resp);
//        }
    }

    private void showSongList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Showing song list...");
        List<Asong> songs = songDAO.getallSongs();
        req.setAttribute("songs", songs);
        req.getRequestDispatcher("/jsp/song.jsp").forward(req, resp);
    }

    private void streamAudio(int id, HttpServletResponse resp) throws IOException {
        System.out.println("Streaming audio for name: " + id);

        Asong song = songDAO.getAudioById(id);
        if (song == null || song.getFile_path() == null) {
            System.err.println("No audio found for name: " + id);
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Audio not found for: " + id);
            return;
        }
        System.out.println("Song "+song);
        // Use NIO Path for better Unicode support
        Path audioPath = Paths.get(song.getFile_path());
        File audioFile = audioPath.toFile();

        System.out.println("Full path to audio: " + audioFile.getAbsolutePath());

        if (!audioFile.exists()) {
            System.err.println("Audio file not found at: " + audioFile.getAbsolutePath());
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Audio file not found");
            return;
        }

        // Set response headers
        resp.setContentType("audio/mpeg");
        resp.setContentLength((int) audioFile.length());
        resp.setHeader("Accept-Ranges", "bytes");
        resp.setHeader("Cache-Control", "no-cache");

        // Properly encode filename for Content-Disposition
        String encodedFileName = URLEncoder.encode(audioFile.getName(), StandardCharsets.UTF_8.toString())
                .replace("+", "%20");
        resp.setHeader("Content-Disposition", "inline; filename=\"" + encodedFileName + "\"");

        try (OutputStream out = resp.getOutputStream();
             FileInputStream in = new FileInputStream(audioFile)) {

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
                // Flush periodically to prevent connection timeouts
                if (bytesRead == buffer.length) {
                    out.flush();
                }
            }

            System.out.println("Audio streamed successfully.");

        } catch (IOException e) {
            System.err.println("Error streaming audio: " + e.getMessage());
            if (!resp.isCommitted()) {
                resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error streaming audio");
            }
            // Log the full stack trace for debugging
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}