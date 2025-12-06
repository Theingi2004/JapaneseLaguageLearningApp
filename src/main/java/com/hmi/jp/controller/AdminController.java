package com.hmi.jp.controller;

import java.io.IOException;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Aaudio;
import com.hmi.jp.entity.Aimage;
import com.hmi.jp.entity.Akanji;
import com.hmi.jp.entity.Alesson;
import com.hmi.jp.entity.Asetence;
import com.hmi.jp.entity.Asong;
import com.hmi.jp.entity.Avoca;
import com.hmi.jp.model.AaudioDAO;
import com.hmi.jp.model.AimageDAO;
import com.hmi.jp.model.AkanjiDAO;
import com.hmi.jp.model.AlessonDAO;
import com.hmi.jp.model.AsetenceDAO;
import com.hmi.jp.model.AsongDAO;
import com.hmi.jp.model.AvocaDAO;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/admin")

public class AdminController extends HttpServlet{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@Resource(name="jdbc/japanlanguage")

	private DataSource dataSource;
	private AimageDAO imageDAO;
	private AaudioDAO audioDAO;
	private AsongDAO songDAO;
	private AkanjiDAO kanjiDAO;
	private AlessonDAO lessonDAO;
	private AsetenceDAO setenceDAO;
	private AvocaDAO vocaDAO;
	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		audioDAO=new AaudioDAO(dataSource);
		imageDAO=new AimageDAO(dataSource);
		songDAO=new AsongDAO(dataSource);
		kanjiDAO=new AkanjiDAO(dataSource);
		lessonDAO=new AlessonDAO(dataSource);
		setenceDAO=new AsetenceDAO(dataSource);
		vocaDAO=new AvocaDAO(dataSource);
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String mode=req.getParameter("mode");
		if(mode==null || mode.isEmpty()) {
			System.out.println("Admin Mode is null or empty");
			showAdminPage(req,resp);
			return;
		}
		switch(mode) {
		case "ADMIN":
			System.out.println("ADMIN MODE = "+mode);
			showAdminPage(req, resp);
			 break;
		case "SETENCELIST":
			System.out.println("SETENCE MODE = "+mode);
			setenceList(req,resp);
			 break;
		case "KANJILIST":
			System.out.println("KANJI MODE = "+mode);
			kanjiList(req,resp);
			 break;
		case "AUDIOLIST":
			System.out.println("AUDIO MODE = "+mode);
			 audioList(req,resp);
			  break;
		case "AUDIO_ADD":
			System.out.println("ADD MODE = "+mode);
			addAudio(req,resp);
			break;
		case "AUDIO_DELETE":
			System.out.println("DELETE MODE = "+mode);
			deleteAudio(req,resp);
			 break;
		case "AUDIO_SEARCH":
			System.out.println("SEARCH MODE = "+mode);
			searchAudio(req,resp);
			break;
		case "AUDIO_UPDATE":
			System.out.println("UPDATE MODE = "+mode);
			updateAudio(req,resp);
			break;
		case "IMAGELIST":
			System.out.println("IMAGE MODE = "+mode);
			imageList(req,resp);
			 break;
		case "IMAGE_ADD":
			System.out.println("ADD IMAGE MODE = "+mode);
			addImage(req,resp);
			break;
		case "IMAGE_UPDATE":
			System.out.println("IMAGE MODE = "+mode);
			updateImage(req,resp);
			break;
		case "IMAGE_DELETE":
			System.out.println("DELETE IMAGE MODE = "+mode);
			deleteImage(req,resp);
			break;
		case "IMAGE_SEARCH":
			System.out.println("SEARCH IMAGE MODE = "+mode);
			searchImage(req,resp);
			break;
		case "SONGLIST":
			System.out.println("SONG MODE = "+mode);
			songList(req,resp);
			 break;
		case "SONG_DELETE":
			System.out.println("DELTE SONG MODE = "+mode);
			deleteSong(req,resp);
			 break;
		case "SONG_UPDATE":
			System.out.println("UPDATE SONG MODE = "+mode);
			updateSong(req,resp);
			break;
		case "SONG_ADD":
			System.out.println("ADD SONG MODE = "+mode);
			addSong(req,resp);
			break;
		case "SONG_SEARCH":
			System.out.println("SEARCH SONG MODE = "+mode);
			searchSong(req,resp);
			break;
		case "KANJILLIST":
			System.out.println("KANJI LIST MODE = "+mode);
			kanjiList(req,resp);
			break;
		case "KANJI_DELETE":
			System.out.println("KANJI DELETE MODE = "+mode);
			deleteKanji(req,resp);
			break;
		case "KANJI_UPDATE":
			System.out.println("KANJI UPDATE MODE = "+mode);
			updateKanji(req,resp);
			break;
		case "KANJI_ADD":
			System.out.println("KANJI ADD MODE = "+mode);
			addKanji(req,resp);
			break;
		case "KANJI_SEARCH":
			System.out.println("KANJI SEARCH MODE = "+mode);
			searchKanji(req,resp);
			break;
		case "SETENCELLIST":
			System.out.println("SETENCE LIST MODE = "+mode);
			setenceList(req,resp);
			break;
		case "SETENCE_DELETE":
			System.out.println("SETENCE DELETE MODE = "+mode);
			deleteSetence(req,resp);
			break;
		case "SETENCE_UPDATE":
			System.out.println("SETENCE UPDATE MODE = "+mode);
			updateSetence(req,resp);
			break;
		case "SETENCE_ADD":
			System.out.println("SETENCE ADD MODE = "+mode);
			addSetence(req,resp);
			break;
		case "SETENCE_SEARCH":
			System.out.println("KANJI SEARCH MODE = "+mode);
			searchSetence(req,resp);
			break;
		case "VOCALIST":
			System.out.println("VOCA LIST MODE = "+mode);
			vocaList(req,resp);
			break;
		case "VOCA_DELETE":
			System.out.println("VOCA DELETE MODE = "+mode);
			deleteVoca(req,resp);
			break;
		case "VOCA_UPDATE":
			System.out.println("VOCA UPDATE MODE = "+mode);
			updateVoca(req,resp);
			break;
		case "VOCA_ADD":
			System.out.println("VOCA ADD MODE = "+mode);
			addVoca(req,resp);
			break;
		case "VOCA_SEARCH":
			System.out.println("VOCA SEARCH MODE = "+mode);
			searchVoca(req,resp);
			break;
		default:
	        System.out.println("UNKNOWN MODE = " + mode);
	        mode ="ADMIN";
	         break;

		}
	}

	private void showAdminPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		req.setAttribute("mode", "ADMIN");
		req.getRequestDispatcher("/jsp/admin.jsp").forward(req, resp);
	}

	private void audioList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("I am in audioList");
		List<Aaudio> audioes=audioDAO.getallAudioes();
		req.setAttribute("audioes", audioes);
		req.getRequestDispatcher("/jsp/audio_list.jsp").forward(req, resp);
	}

	private void searchAudio(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
			String filePath = req.getParameter("file_path");
		    List<Aaudio> searchResults = audioDAO.searchAudio(filePath);
		    req.setAttribute("audioes", searchResults);
		    req.setAttribute("searchValue", filePath); // Optional: to preserve input
		    req.getRequestDispatcher("/jsp/audio_list.jsp").forward(req, resp);
	}

	private void addAudio(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String file_path=req.getParameter("audiofile_path");
		int id=Integer.parseInt(req.getParameter("audio_id"));
		boolean status = true;
		System.out.println("Status "+status);
		Aaudio audio=new Aaudio(id,file_path,status);
		audioDAO.addAudio(audio);
		List<Aaudio> updatedList=audioDAO.getallAudioes();
		req.setAttribute("audioes", updatedList);
		req.setAttribute("addSuceessMessage", "Audio added successfully!");
		req.getRequestDispatcher("/jsp/audio_list.jsp").forward(req, resp);
	}

	private void updateAudio(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("audio_id"));
		String file_path=req.getParameter("audiofile_path");
		Aaudio audio=new Aaudio(id,file_path);
		audioDAO.updateAudio(audio);
		List<Aaudio> updatedList = audioDAO.getallAudioes();
		req.setAttribute("audioes", updatedList);
		req.setAttribute("updateSuccessMessage", "Audio updated successfully!");
		req.getRequestDispatcher("/jsp/audio_list.jsp").forward(req, resp);
	}

	private void deleteAudio(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		// TODO Auto-generated method stub
		System.out.println("I am in deleteAudio");
		int id=Integer.parseInt(req.getParameter("id"));
		System.out.println("id in delete mode = "+id);
		boolean success=audioDAO.deleteAudio(id);
		List<Aaudio> updatedList = audioDAO.getallAudioes();
		req.setAttribute("audioes", updatedList);
		req.setAttribute("successMessage", "Audio deleted successfully!");
		req.getRequestDispatcher("/jsp/audio_list.jsp").forward(req, resp);
	}

	private void imageList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in imageList");
		List<Aimage> images=imageDAO.getallImages();
		req.setAttribute("images", images);
		req.getRequestDispatcher("/jsp/image_list.jsp").forward(req, resp);
	}

	private void addImage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String imagefile_path=req.getParameter("imagefile_path");
		int id=Integer.parseInt(req.getParameter("image_id"));
		boolean status = true;
		System.out.println("Status "+status);
		Aimage image=new Aimage(id,imagefile_path,status);
		imageDAO.addImage(image);
		List<Aimage> updatedList=imageDAO.getallImages();
		req.setAttribute("images", updatedList);
		req.setAttribute("addSuceessMessage", "Image added successfully!");
		req.getRequestDispatcher("/jsp/image_list.jsp").forward(req, resp);
	}

	private void updateImage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("image_id"));
		String file_path=req.getParameter("imagefile_path");
		Aimage image=new Aimage(id,file_path);
		imageDAO.updateImage(image);
		List<Aimage> updatedList = imageDAO.getallImages();
		System.out.println("I am in updated List");
		req.setAttribute("images", updatedList);
		System.out.println("I am in req.setAttribute");
		req.setAttribute("updateSuccessMessage", "Image updated successfully!");
		req.getRequestDispatcher("/jsp/image_list.jsp").forward(req, resp);
	//	resp.sendRedirect("/jsp/image_list.jsp");
	}

	private void deleteImage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in deleteImage");
		int id=Integer.parseInt(req.getParameter("id"));
		System.out.println("id in delete mode = "+id);
		boolean success=imageDAO.deleteImage(id);
		List<Aimage> updatedList = imageDAO.getallImages();
		req.setAttribute("images", updatedList);
		req.setAttribute("successMessage", "Image deleted successfully!");
		req.getRequestDispatcher("/jsp/image_list.jsp").forward(req, resp);
	}

	private void searchImage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String filePath = req.getParameter("file_path");
	    List<Aimage> searchResults = imageDAO.searchImage(filePath);
	    req.setAttribute("images", searchResults);
	    req.setAttribute("searchValue", filePath); // Optional: to preserve input
	    req.getRequestDispatcher("/jsp/image_list.jsp").forward(req, resp);
	}

	private void songList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in songList");
		List<Asong> songs=songDAO.getallSongs();
		List<Aaudio> audioes=audioDAO.getallAudioes();
		req.setAttribute("audioes", audioes);
		req.setAttribute("songs", songs);
		req.getRequestDispatcher("/jsp/song_list.jsp").forward(req, resp);
	}

	private void deleteSong(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in deleteSong");
		int id=Integer.parseInt(req.getParameter("id"));
		System.out.println("id in delete song = "+id);
		boolean success=songDAO.deleteSong(id);
		List<Asong> updatedList =songDAO.getallSongs();
		req.setAttribute("songs", updatedList);
		req.setAttribute("successMessage", "Song deleted successfully!");
		req.getRequestDispatcher("/jsp/song_list.jsp").forward(req, resp);
	}

	private void updateSong(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("song_id"));
		String name=req.getParameter("song_name");
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		System.out.println("audio_id"+audio_id);
		Asong song=new Asong(id,name,audio_id);
		songDAO.updateSong(song);
		List<Asong> updatedList = songDAO.getallSongs();
		System.out.println("I am in updated List");
		req.setAttribute("songs", updatedList);
		System.out.println("I am in req.setAttribute");
		req.setAttribute("updateSuccessMessage", "Song updated successfully!");
		req.getRequestDispatcher("/jsp/song_list.jsp").forward(req, resp);
	}
	private void addSong(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=req.getParameter("song_name");
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		boolean status = true;
		System.out.println("Status "+status);
		Asong song=new Asong(name,audio_id,status);
		songDAO.addSong(song);
		List<Asong> updatedList=songDAO.getallSongs();
		req.setAttribute("songs", updatedList);
		req.setAttribute("addSucceessMessage", "Song added successfully!");
		req.getRequestDispatcher("/jsp/song_list.jsp").forward(req, resp);
	}
	private void searchSong(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name = req.getParameter("name");
	    List<Asong> searchResults = songDAO.searchSong(name);
	    req.setAttribute("songs", searchResults);
	    req.setAttribute("searchValue", name); // Optional: to preserve input
	    req.getRequestDispatcher("/jsp/song_list.jsp").forward(req, resp);
	}
	private void kanjiList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in kanjiList");
		List<Akanji> kanjies=kanjiDAO.getallKanjies();
		List<Aaudio> audioes=audioDAO.getallAudioes();
		List<Alesson> lessons=lessonDAO.getallLessons();
		req.setAttribute("audioes", audioes);
		req.setAttribute("lessons", lessons);
		req.setAttribute("kanjies", kanjies);
		req.getRequestDispatcher("/jsp/kanji_list.jsp").forward(req, resp);
	}


	private void searchKanji(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String romaji = req.getParameter("romaji");
	    System.out.println("romaji "+romaji);
	    List<Akanji> searchResults = kanjiDAO.searchKanji(romaji);
	    System.out.println("searchValue "+searchResults);
	    req.setAttribute("kanjies", searchResults);
	    req.setAttribute("searchValue", romaji); // Optional: to preserve input
	    req.getRequestDispatcher("/jsp/kanji_list.jsp").forward(req, resp);
	}

	private void addKanji(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int kanji_id=Integer.parseInt(req.getParameter("kanji_id"));
		String romaji=req.getParameter("romaji");
		String konyomi=req.getParameter("konyomi");
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		int lesson_id=Integer.parseInt(req.getParameter("lesson_id"));
		String kanji_char=req.getParameter("kanji_char");
		boolean status = true;
		System.out.println("true "+true);
		Akanji kanji=new Akanji(kanji_id,lesson_id, audio_id,romaji, konyomi,kanji_char,status);
		kanjiDAO.addKanji(kanji);
		List<Akanji> updatedList=kanjiDAO.getallKanjies();
		req.setAttribute("kanjies", updatedList);
		req.setAttribute("addSucceessMessage", "Kanji added successfully!");
		System.out.println("I am in add List");
		req.getRequestDispatcher("/jsp/kanji_list.jsp").forward(req, resp);
	}

	private void updateKanji(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("kanji_id"));
		int lesson_id=Integer.parseInt(req.getParameter("lesson_id"));
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		String romaji=req.getParameter("romaji");
		String konyomi=req.getParameter("konyomi");
		String kanji_char=req.getParameter("kanji_char");
		Akanji kanjies=new Akanji(id,lesson_id,audio_id,romaji,konyomi,kanji_char);
		kanjiDAO.updateKanji(kanjies);
		List<Akanji> updatedList = kanjiDAO.getallKanjies();
		req.setAttribute("kanjies", updatedList);
		req.setAttribute("updateSuccessMessage", "Kanji updated successfully!");
		System.out.println("I am in req.setAttribute");
		req.getRequestDispatcher("/jsp/kanji_list.jsp").forward(req, resp);
	}

	private void deleteKanji(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in delete kanji");
		int id=Integer.parseInt(req.getParameter("id"));
		System.out.println("id in delete song = "+id);
		boolean success=kanjiDAO.deleteKanji(id);
		List<Akanji> updatedList =kanjiDAO.getallKanjies();
		req.setAttribute("kanjies", updatedList);
		req.setAttribute("successMessage", "kanji deleted successfully!");
		req.getRequestDispatcher("/jsp/kanji_list.jsp").forward(req, resp);
	}
	private void vocaList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in vocaList");
		List<Avoca> vocas=vocaDAO.getallVocas();
		List<Aaudio> audioes=audioDAO.getallAudioes();
		List<Alesson> lessons=lessonDAO.getallLessons();
		List<Aimage> images=imageDAO.getallImages();
		req.setAttribute("audioes", audioes);
		req.setAttribute("lessons", lessons);
		req.setAttribute("images", images);
		req.setAttribute("vocas", vocas);
		req.getRequestDispatcher("/jsp/voca_list.jsp").forward(req, resp);
	}

	private void searchVoca(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String meaning = req.getParameter("meaning");
	    System.out.println("meaning "+meaning);
	    List<Avoca> searchResults = vocaDAO.searchVoca(meaning);
	    System.out.println("searchValue "+searchResults);
	    req.setAttribute("vocas", searchResults);
	    req.setAttribute("searchValue", meaning); // Optional: to preserve input
	    req.getRequestDispatcher("/jsp/voca_list.jsp").forward(req, resp);
	}

	private void addVoca(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String romaji=req.getParameter("romaji");
		String meaning=req.getParameter("meaning");
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		int lesson_id=Integer.parseInt(req.getParameter("lesson_id"));
		int image_id=Integer.parseInt(req.getParameter("image_id"));
		String japan=req.getParameter("japan");
		boolean status = true;
		System.out.println("true "+true);
		Avoca voca=new Avoca(lesson_id,romaji, meaning,japan, audio_id,image_id,status);
		vocaDAO.addVoca(voca);
		List<Avoca> updatedList=vocaDAO.getallVocas();
		req.setAttribute("vocas", updatedList);
		req.setAttribute("addSucceessMessage", "Vocabulary added successfully!");
		System.out.println("I am in add List");
		req.getRequestDispatcher("/jsp/voca_list.jsp").forward(req, resp);
	}

	private void updateVoca(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("voca_id"));
		int lesson_id=Integer.parseInt(req.getParameter("lesson_id"));
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		int image_id=Integer.parseInt(req.getParameter("image_id"));
		String romaji=req.getParameter("romaji");
		String meaning=req.getParameter("meaning");
		String japan=req.getParameter("japan");
		Avoca vocas=new Avoca(id,lesson_id,romaji,meaning,japan,audio_id,image_id);
		vocaDAO.updateVoca(vocas);
		List<Avoca> updatedList = vocaDAO.getallVocas();
		req.setAttribute("vocas", updatedList);
		req.setAttribute("updateSuccessMessage", "Vocabulary updated successfully!");
		System.out.println("I am in req.setAttribute");
		req.getRequestDispatcher("/jsp/voca_list.jsp").forward(req, resp);
	}

	private void deleteVoca(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in delete Voca");
		int id=Integer.parseInt(req.getParameter("id"));
		System.out.println("id in delete voca = "+id);
		boolean success=vocaDAO.deleteVoca(id);
		List<Avoca> updatedList =vocaDAO.getallVocas();
		req.setAttribute("vocas", updatedList);
		req.setAttribute("successMessage", "Vocabulary deleted successfully!");
		req.getRequestDispatcher("/jsp/voca_list.jsp").forward(req, resp);
	}
	private void setenceList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in setenceList");
		List<Asetence> setences=setenceDAO.getallSetences();
		List<Aaudio> audioes=audioDAO.getallAudioes();
		List<Alesson> lessons=lessonDAO.getallLessons();
		req.setAttribute("audioes", audioes);
		req.setAttribute("lessons", lessons);
		req.setAttribute("setences", setences);
		req.getRequestDispatcher("/jsp/setence_list.jsp").forward(req, resp);
	}

	private void searchSetence(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String meaning = req.getParameter("meaning");
	    System.out.println("meaning "+meaning);
	    List<Asetence> searchResults = setenceDAO.searchSetence(meaning);
	    System.out.println("searchValue "+searchResults);
	    req.setAttribute("setences", searchResults);
	    req.setAttribute("searchValue", meaning); // Optional: to preserve input
	    req.getRequestDispatcher("/jsp/setence_list.jsp").forward(req, resp);
	}

	private void addSetence(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String romaji=req.getParameter("romaji");
		String meaning=req.getParameter("meaning");
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		int lesson_id=Integer.parseInt(req.getParameter("lesson_id"));
		String japan=req.getParameter("japan");
		boolean status = true;
		System.out.println("true "+true);
		Asetence setence=new Asetence(lesson_id,romaji, meaning,japan, audio_id,status);
		setenceDAO.addSetence(setence);
		List<Asetence> updatedList=setenceDAO.getallSetences();
		req.setAttribute("setences", updatedList);
		req.setAttribute("addSucceessMessage", "Setence added successfully!");
		System.out.println("I am in add List");
		req.getRequestDispatcher("/jsp/setence_list.jsp").forward(req, resp);
	}

	private void updateSetence(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("setence_id"));
		int lesson_id=Integer.parseInt(req.getParameter("lesson_id"));
		int audio_id=Integer.parseInt(req.getParameter("audio_id"));
		String romaji=req.getParameter("romaji");
		String meaning=req.getParameter("meaning");
		String japan=req.getParameter("japan");
		Asetence setences=new Asetence(id,lesson_id,romaji,meaning,japan,audio_id);
		setenceDAO.updateSetence(setences);
		List<Asetence> updatedList = setenceDAO.getallSetences();
		req.setAttribute("setences", updatedList);
		req.setAttribute("updateSuccessMessage", "Setence updated successfully!");
		System.out.println("I am in req.setAttribute");
		req.getRequestDispatcher("/jsp/setence_list.jsp").forward(req, resp);
	}

	private void deleteSetence(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("I am in delete Sentence");
		int id=Integer.parseInt(req.getParameter("id"));
		System.out.println("id in delete sentence = "+id);
		boolean success=setenceDAO.deleteSentense(id);
		List<Asetence> updatedList =setenceDAO.getallSetences();
		req.setAttribute("setences", updatedList);
		req.setAttribute("successMessage", "Sentence deleted successfully!");
		req.getRequestDispatcher("/jsp/setence_list.jsp").forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(req,resp);
	}

}
