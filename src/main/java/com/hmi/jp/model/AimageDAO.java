package com.hmi.jp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.hmi.jp.entity.Aimage;

import jakarta.annotation.Resource;

public class AimageDAO {
	@Resource(name="jdbc/japanlanguage")
	private final DataSource dataSource;
    private Statement stmt;
    private PreparedStatement pstmt;


	public AimageDAO(DataSource dataSource) {
		super();
		this.dataSource=dataSource;
	}

	//Add
		public boolean addImage(Aimage image) {
			String sql="INSERT INTO IMAGES(image_id,imagefile_path,status) VALUES(?,?,?);";
			try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setInt(1, image.getImage_id());
				pstmt.setString(2, image.getImagefile_path());
				pstmt.setBoolean(3, image.getStatus());
				int status=pstmt.executeUpdate();
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;
		}

	//Retrieve all image
		public List<Aimage> getallImages(){
			List<Aimage> imageList=new ArrayList<>();
			String sql="select * from images WHERE status = true";
			try {
				Connection con=dataSource.getConnection();
				stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(sql);
				while(rs.next()) {
					Aimage image=new Aimage(
							rs.getInt("image_id"),
							rs.getString("imagefile_path"),
							rs.getBoolean("status")
							);
					imageList.add(image);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return imageList;
		}

	//find image by id
		public Aimage findImagebyId(int id) {
		    Aimage image = null;
		    String sql = "SELECT * FROM images WHERE image_id = ?";

		    try (Connection connection = dataSource.getConnection();
		         PreparedStatement stmt = connection.prepareStatement(sql)) {

		        stmt.setInt(1, id);
		        ResultSet rs = stmt.executeQuery();

		        if (rs.next()) {
		            image = new Aimage(
		                rs.getInt("image_id"),
		                rs.getString("imagefile_path"),
		                rs.getBoolean("status")
		            );
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		    return image;
		}

	//update audio
		public boolean updateImage(Aimage image) {
			String sql="update images set imagefile_path=? where image_id=?";
			try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setString(1,image.getImagefile_path());
				pstmt.setInt(2,image.getImage_id());
				int status=pstmt.executeUpdate();
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;
		}

	//delete image
		public boolean deleteImage(int image_id) {
			 String sql = "UPDATE images SET status = false WHERE image_id = ?;";
			 try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setInt(1, image_id);
				int status=pstmt.executeUpdate();
				System.out.println("status = "+status);
				return status>0;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return false;
		}

		public List<Aimage> searchImage(String file_path){

			String sql="SELECT * FROM images WHERE imagefile_path LIKE ? ";
			List<Aimage> imageList=new ArrayList<>();
			try {
				Connection con=dataSource.getConnection();
				pstmt=con.prepareStatement(sql);
				pstmt.setString(1, "%"+file_path+"%");
				ResultSet rs=pstmt.executeQuery();
				while(rs.next()) {
					Aimage image=new Aimage(
							rs.getInt("image_id"),
							rs.getString("imagefile_path")
							);
					imageList.add(image);

				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return imageList;
		}

}
