package com.hmi.jp.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.sql.DataSource;

import com.hmi.jp.entity.CharEntity;
import com.hmi.jp.model.CharDAO;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/char")
public class CharController extends HttpServlet {

    /**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@Resource(name = "jdbc/japanlanguage")
    private DataSource dataSource;
    private CharDAO charDAO;

    @Override
    public void init() throws ServletException {
        charDAO = new CharDAO(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Set character encoding
        req.setCharacterEncoding("UTF-8");

        // Log request details for debugging
        System.out.println("Request URL: " + req.getRequestURL());
        System.out.println("Query String: " + req.getQueryString());

        String romaji = req.getParameter("romaji");
        System.out.println("Received romaji parameter: " + romaji);

        if (romaji == null || romaji.isEmpty()) {
            System.err.println("Romaji parameter is missing or empty");
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "romaji parameter is required");
            return;
        }

        // Get audio file information from database
        CharEntity character = charDAO.getAudiobyRomaji(romaji);
        if (character == null || character.getAudiofilePath() == null) {
            System.err.println("No audio found for romaji: " + romaji);
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Audio not found for: " + romaji);
            return;
        }

        String relativePath = character.getAudiofilePath(); // e.g. "audios/あ.mp3"
        String fullPath = getServletContext().getRealPath(relativePath);



        // Verify file exists
        File audioFile = new File(fullPath);
        if (!audioFile.exists()) {
            System.err.println("Audio file not found at: " + fullPath);
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Audio file not found");
            return;
        }

        // Set response headers
        resp.setContentType("audio/mpeg");
        resp.setContentLength((int) audioFile.length());
        resp.setHeader("Accept-Ranges", "bytes");
        resp.setHeader("Cache-Control", "no-cache");

        // Stream the audio file
        try (InputStream in = new FileInputStream(audioFile);
             OutputStream out = resp.getOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            System.out.println("Audio file streamed successfully");

        } catch (IOException e) {
            System.err.println("Error streaming audio file: " + e.getMessage());
            if (!resp.isCommitted()) {
                resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error streaming audio");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}