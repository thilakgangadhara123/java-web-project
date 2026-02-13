package com.vcube.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vcube.dto.LoginModel;
import com.vcube.dto.Student;

public class StudentDao implements StudentDaoInterface {
	String status="failure";

	@Override
	public String insertstudent(Student s) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
			PreparedStatement ps=con.prepareStatement("insert into students(fullname,username, password) values(?, ?, ?)");
			ps.setString(1,s.getFullname());
			ps.setString(2,s.getUsername());
			ps.setString(3,s.getPassword());
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println("row(s) are affected");
				status="success";
			}else{
				System.out.println("something went wrong");
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
		return status;
		
	}
public String selectstudent(LoginModel lm) {
		
		try	{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
			PreparedStatement ps = con.prepareStatement("select * from students where username = ? and password = ?");
			ps.setString(1,lm.getUsername());
			ps.setString(2, lm.getPassword());
			ResultSet rs = ps.executeQuery();
			int count=0;
			while(rs.next()) {
				count++;
			}
			if(count>0) {
				status = "success";
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		return status;
	}



}
