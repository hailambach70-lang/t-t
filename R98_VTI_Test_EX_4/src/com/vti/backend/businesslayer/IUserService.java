package com.vti.backend.businesslayer;

import java.sql.SQLException;
import java.util.List;

import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.entity.User;

public interface IUserService {

	List<Employee> getEmployeeByProjectID(int projectId) throws ClassNotFoundException, SQLException;

	List<Manager> getAllManagers() throws SQLException, ClassNotFoundException;

	User login(String email, String password) throws ClassNotFoundException, SQLException;
}
