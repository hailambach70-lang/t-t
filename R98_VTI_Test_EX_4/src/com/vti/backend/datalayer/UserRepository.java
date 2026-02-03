package com.vti.backend.datalayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.entity.Role;
import com.vti.entity.User;
import com.vti.utils.JdbcUtils;

public class UserRepository implements IUserRepository {
	private JdbcUtils jdbcUtils;

	public UserRepository() throws FileNotFoundException, IOException {
		super();
		jdbcUtils = new JdbcUtils();
	}

	@Override
	public List<Employee> getEmployeeByProjectID(int projectId) throws ClassNotFoundException, SQLException {
		String sql = "SELECT * FROM test_ex4.users WHERE project_id = ? AND role = 'EMPLOYEE'";
		PreparedStatement preparedStatement = jdbcUtils.createPrepareStatement(sql);
		preparedStatement.setInt(1, projectId);
		ResultSet resultSet = preparedStatement.executeQuery();
		List<Employee> listEmployees = new ArrayList<Employee>();
		while (resultSet.next()) {
			Employee employee = new Employee(resultSet.getInt("id"), resultSet.getString("full_name"),
					resultSet.getString("email"), resultSet.getString("password"), resultSet.getInt("project_id"),
					Role.valueOf(resultSet.getString("role")), resultSet.getString("pro_skill"));
			listEmployees.add(employee);
		}

		return listEmployees;
	}

	@Override
	public List<Manager> getAllManagers() throws SQLException, ClassNotFoundException {

		List<Manager> listManagers = new ArrayList<>();
		String sql = "SELECT * FROM test_ex4.users WHERE role = 'MANAGER'";
		ResultSet resultSet = jdbcUtils.executeQuery(sql);
		while (resultSet.next()) {
			Manager manager = new Manager(resultSet.getInt("id"), resultSet.getString("full_name"),
					resultSet.getString("email"), resultSet.getString("password"), resultSet.getInt("project_id"),
					resultSet.getInt("exp_in_year"));

			listManagers.add(manager);
		}
		return listManagers;
	}

	@Override
	public User login(String email, String password) throws ClassNotFoundException, SQLException {
		String sql = "SELECT * FROM test_ex4.users WHERE email = ? AND password = ?";
		PreparedStatement preStatement = jdbcUtils.createPrepareStatement(sql);
		preStatement.setString(1, email);
		preStatement.setString(2, password);
		ResultSet resultSet = preStatement.executeQuery();

		if (resultSet.next()) {
			String role = resultSet.getString("role");
			if ("MANAGER".equalsIgnoreCase(role)) {
				Manager manager = new Manager(resultSet.getInt("id"), resultSet.getString("full_name"), email, password,
						resultSet.getInt("project_id"), resultSet.getInt("exp_in_year"));
				return manager;
			} else if ("EMPLOYEE".equalsIgnoreCase(role)) {
				Employee employee = new Employee(resultSet.getInt("id"), resultSet.getString("full_name"),
						resultSet.getString("email"), resultSet.getString("password"), resultSet.getInt("project_id"),
						Role.valueOf(resultSet.getString("role")), resultSet.getString("pro_skill"));
				return employee;
			}
		}

		return null;
	}

}
