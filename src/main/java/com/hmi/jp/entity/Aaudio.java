package com.hmi.jp.entity;

public class Aaudio {

	private int audio_id;
	private String audiofile_path;
	private boolean status = true;

	public int getAudio_id() {
		return audio_id;
	}

	public void setAudio_id(int audio_id) {
		this.audio_id = audio_id;
	}

	public String getAudiofile_path() {
		return audiofile_path;
	}

	public void setAudiofile_path(String audiofile_path) {
		this.audiofile_path = audiofile_path;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public Aaudio(int audio_id, String audiofile_path) {
		super();
		this.audiofile_path = audiofile_path;
	}

	public Aaudio(String audiofile_path) {
		super();
		this.audiofile_path = audiofile_path;
	}

	public Aaudio() {
		super();
	}

	public Aaudio(int audio_id, String audiofile_path, boolean status) {
		super();
		this.audio_id = audio_id;
		this.audiofile_path = audiofile_path;
		this.status = status;
	}

	// for creating new audio
	public Aaudio(String audiofile_path, boolean status) {
		super();
		this.audiofile_path = audiofile_path;
		this.status = true;
	}
}
