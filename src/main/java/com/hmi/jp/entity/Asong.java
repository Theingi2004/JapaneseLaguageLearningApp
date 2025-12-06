package com.hmi.jp.entity;
public class Asong {
	int song_id;
	String song_name;
	int audio_id;
	String file_path;
	public Asong() {
		super();
	}

	public int getSong_id() {
		return song_id;
	}

	public void setSong_id(int song_id) {
		this.song_id = song_id;
	}

	public String getSong_name() {
		return song_name;
	}

	public void setSong_name(String song_name) {
		this.song_name = song_name;
	}

	public int getAudio_id() {
		return audio_id;
	}

	public void setAudio_id(int audio_id) {
		this.audio_id = audio_id;
	}

	public String getFile_path() {
		return file_path;
	}

	public void setFile_path(String file_path) {
		this.file_path = file_path;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}
	boolean status;

	public Asong(int song_id) {
		super();
		this.song_id = song_id;
	}

	public Asong(String song_name, int audio_id, String file_path) {
		super();
		this.song_name = song_name;
		this.audio_id = audio_id;
		this.file_path = file_path;
	}

	public Asong(int song_id, String song_name, int audio_id) {
		super();
		this.song_id = song_id;
		this.song_name = song_name;
		this.audio_id = audio_id;
	}
	public Asong( String song_name, int audio_id,boolean status) {
		super();
		this.song_name = song_name;
		this.audio_id = audio_id;
		this.status=true;
	}
	public Asong(int song_id, String song_name,int audio_id, String file_path) {
		super();
		this.song_id = song_id;
		this.song_name = song_name;
		this.audio_id=audio_id;
		this.file_path=file_path;
	}
	public Asong(int song_id, String song_name,String file_path) {
		super();
		this.song_id = song_id;
		this.song_name = song_name;
		this.file_path = file_path;
	}


}
