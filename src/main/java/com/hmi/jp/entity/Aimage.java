package com.hmi.jp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Aimage {
	private int image_id;
	public Aimage() {
		super();
	}
	public int getImage_id() {
		return image_id;
	}
	public void setImage_id(int image_id) {
		this.image_id = image_id;
	}
	public String getImagefile_path() {
		return imagefile_path;
	}
	public void setImagefile_path(String imagefile_path) {
		this.imagefile_path = imagefile_path;
	}
	public Aimage(int image_id, String imagefile_path, Boolean status) {
		super();
		this.image_id = image_id;
		this.imagefile_path = imagefile_path;
		this.status = status;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
	private String imagefile_path;
	private Boolean status;

	public Aimage(String imagefile_path,Boolean status) {
		super();
		this.imagefile_path = imagefile_path;
		this.status=status;
	}
	public Aimage(int image_id,String imagefile_path) {
		super();
		this.image_id=image_id;
		this.imagefile_path = imagefile_path;
	}

}
