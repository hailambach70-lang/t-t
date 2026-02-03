package com.vti.backend.presentationlayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.businesslayer.IUserService;
import com.vti.backend.businesslayer.UserService;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.entity.User;

public class UserController {
	private IUserService userService;

	public UserController() throws FileNotFoundException, IOException {
		super();
		userService = new UserService();

	}

	public List<Employee> getEmployeeByProjectID(int projectId) throws ClassNotFoundException, SQLException {

		return userService.getEmployeeByProjectID(projectId);
	}

	public List<Manager> getAllManagers() throws SQLException, ClassNotFoundException {
		return userService.getAllManagers();
	}

	public User login(String email, String password) throws ClassNotFoundException, SQLException {
		return userService.login(email, password);
	}

}
