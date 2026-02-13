package com.vcube.dao;

import com.vcube.dto.LoginModel;
import com.vcube.dto.Student;

public interface StudentDaoInterface {
	public String insertstudent(Student s);
	public String selectstudent(LoginModel lm);

}
