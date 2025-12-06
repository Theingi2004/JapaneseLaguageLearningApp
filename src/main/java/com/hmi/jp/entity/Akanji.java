package com.hmi.jp.entity;

public class Akanji {
	private int id,lesson_id,audio_id;
	private String romaji,konyomi,kanji_char;
	private boolean status;
	public Akanji(int lesson_id, int audio_id, String romaji, String konyomi,String kanji_char,boolean status) {
		super();
		this.lesson_id = lesson_id;
		this.audio_id = audio_id;
		this.romaji = romaji;
		this.konyomi = konyomi;
		this.status   =true;

	}
	public int getId() {
		return id;
	}
	public Akanji(int id, int lesson_id, int audio_id, String romaji, String konyomi, String kanji_char,
			boolean status) {
		super();
		this.id = id;
		this.lesson_id = lesson_id;
		this.audio_id = audio_id;
		this.romaji = romaji;
		this.konyomi = konyomi;
		this.kanji_char = kanji_char;
		this.status = status;
	}
	public Akanji() {
		super();
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getLesson_id() {
		return lesson_id;
	}
	public void setLesson_id(int lesson_id) {
		this.lesson_id = lesson_id;
	}
	public int getAudio_id() {
		return audio_id;
	}
	public void setAudio_id(int audio_id) {
		this.audio_id = audio_id;
	}
	public String getRomaji() {
		return romaji;
	}
	public void setRomaji(String romaji) {
		this.romaji = romaji;
	}
	public String getKonyomi() {
		return konyomi;
	}
	public void setKonyomi(String konyomi) {
		this.konyomi = konyomi;
	}
	public String getKanji_char() {
		return kanji_char;
	}
	public void setKanji_char(String kanji_char) {
		this.kanji_char = kanji_char;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public Akanji(int id, int lesson_id, String romaji, String konyomi,String kanji_char, int audio_id) {
		super();
		this.id = id;
		this.lesson_id = lesson_id;
		this.romaji = romaji;
		this.konyomi = konyomi;
		this.kanji_char=kanji_char;
		this.audio_id = audio_id;
	}
	public Akanji(int id, int lesson_id, int audio_id, String romaji, String konyomi, String kanji_char) {
		super();
		this.id = id;
		this.lesson_id = lesson_id;
		this.audio_id = audio_id;
		this.romaji = romaji;
		this.konyomi = konyomi;
		this.kanji_char = kanji_char;
	}

}
