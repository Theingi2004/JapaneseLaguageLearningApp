package com.hmi.jp.entity;
public class Asetence {
	private int id,lesson_id,audio_id;
	private String romaji,meaning,japan;
	private Boolean status;
	public Asetence(int id, int lesson_id, String romaji, String meaning, String japan, int audio_id) {
		super();
		this.id = id;
		this.lesson_id = lesson_id;
		this.romaji = romaji;
		this.meaning = meaning;
		this.japan = japan;
		this.audio_id = audio_id;
	}
	public int getId() {
		return id;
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
	public String getMeaning() {
		return meaning;
	}
	public void setMeaning(String meaning) {
		this.meaning = meaning;
	}
	public String getJapan() {
		return japan;
	}
	public void setJapan(String japan) {
		this.japan = japan;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
	public Asetence() {
		super();
	}
	public Asetence(int id, int lesson_id, int audio_id, String romaji, String meaning, String japan, Boolean status) {
		super();
		this.id = id;
		this.lesson_id = lesson_id;
		this.audio_id = audio_id;
		this.romaji = romaji;
		this.meaning = meaning;
		this.japan = japan;
		this.status = status;
	}
	public Asetence(int id, int lesson_id, String romaji, String meaning, String japan, int audio_id, Boolean status) {
		super();
		this.id = id;
		this.lesson_id = lesson_id;
		this.romaji = romaji;
		this.meaning = meaning;
		this.japan = japan;
		this.audio_id = audio_id;
		this.status=status;
	}
	public Asetence(int lesson_id, String romaji, String meaning, String japan,int audio_id, Boolean status) {
		super();
		this.lesson_id = lesson_id;
		this.romaji = romaji;
		this.meaning = meaning;
		this.japan = japan;
		this.audio_id = audio_id;
		this.status = true;
	}

}
