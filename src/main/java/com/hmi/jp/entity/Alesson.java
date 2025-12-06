package com.hmi.jp.entity;
public class Alesson {
	private int lesson_id;
	private String lesson_name;
	public int getLesson_id() {
		return lesson_id;
	}
	public void setLesson_id(int lesson_id) {
		this.lesson_id = lesson_id;
	}
	public String getLesson_name() {
		return lesson_name;
	}
	public Alesson() {
		super();
	}
	public Alesson(int lesson_id, String lesson_name) {
		super();
		this.lesson_id = lesson_id;
		this.lesson_name = lesson_name;
	}
	public void setLesson_name(String lesson_name) {
		this.lesson_name = lesson_name;
	}
}
