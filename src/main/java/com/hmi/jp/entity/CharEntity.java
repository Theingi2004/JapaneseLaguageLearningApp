package com.hmi.jp.entity;
public class CharEntity {
	private int id;
	private String japan;
	public CharEntity() {
		super();
	}
	public CharEntity(int id, String japan, String romaji, int audio_id, int lesson_id, String audiofilePath) {
		super();
		this.id = id;
		this.japan = japan;
		this.romaji = romaji;
		this.audio_id = audio_id;
		this.lesson_id = lesson_id;
		this.audiofilePath = audiofilePath;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getJapan() {
		return japan;
	}
	public void setJapan(String japan) {
		this.japan = japan;
	}
	public String getRomaji() {
		return romaji;
	}
	public void setRomaji(String romaji) {
		this.romaji = romaji;
	}
	public int getAudio_id() {
		return audio_id;
	}
	public void setAudio_id(int audio_id) {
		this.audio_id = audio_id;
	}
	public int getLesson_id() {
		return lesson_id;
	}
	public void setLesson_id(int lesson_id) {
		this.lesson_id = lesson_id;
	}
	private String romaji;
	private int audio_id;
	private int lesson_id;
	private String audiofilePath;
	public String getAudiofilePath() {
		return audiofilePath;
	}
	public void setAudiofilePath(String audiofilePath) {
		this.audiofilePath = audiofilePath;
	}
	public CharEntity(String japan, String romaji, int audio_id, int lesson_id) {
		super();
		this.japan = japan;
		this.romaji = romaji;
		this.audio_id = audio_id;
		this.lesson_id = lesson_id;
	}
	public CharEntity( int audio_id,String romaji, String audiofilePath) {
		super();
		this.audio_id = audio_id;
		this.romaji = romaji;
		this.audiofilePath = audiofilePath;
	}
	public CharEntity( int audio_id,String japan,String romaji, String audiofilePath) {
		super();
		this.audio_id = audio_id;
		this.japan		=japan;
		this.romaji = romaji;
		this.audiofilePath = audiofilePath;
	}

}
