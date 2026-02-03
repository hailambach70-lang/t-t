package com.vti.backend.businesslayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.datalayer.IUserRepository;
import com.vti.backend.datalayer.UserRepository;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.entity.User;

public class UserService implements IUserService {
	private IUserRepository userRepository;

	public UserService() throws FileNotFoundException, IOException {
		super();
		userRepository = new UserRepository();

	}

	@Override
	public List<Employee> getEmployeeByProjectID(int projectId) throws ClassNotFoundException, SQLException {

		return userRepository.getEmployeeByProjectID(projectId);
	}

	@Override
	public List<Manager> getAllManagers() throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		return userRepository.getAllManagers();
	}

	@Override
	public User login(String email, String password) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return userRepository.login(email, password);
	}

}
