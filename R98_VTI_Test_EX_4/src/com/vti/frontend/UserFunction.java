package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.presentationlayer.UserController;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.entity.User;
import com.vti.utils.ScannerUtils;

public class UserFunction {
	private UserController userController;

	public UserFunction() throws FileNotFoundException, IOException {
		super();
		userController = new UserController();
	}

	// Question 2. Tìm thành viên là Employee của Project theo ID
	public void getEmployeeByProjectID() throws ClassNotFoundException, SQLException {
		System.out.println("Mời bạn nhập vào ID của Project");
		int projectId = ScannerUtils.inputIntPositive(); // Nhập vào 1 số nguyên dương
		List<Employee> listEmployees = userController.getEmployeeByProjectID(projectId);

		String leftAlignFormat = "| %-2d | %-25s | %-21s |%n";
		System.out.format("+----+---------------------------+-----------------------+%n");
		System.out.format("|ID  | Email                     |   FullName            |%n");
		System.out.format("+----+---------------------------+-----------------------+%n");

		for (Employee employee : listEmployees) {
			System.out.format(leftAlignFormat, employee.getId(), employee.getEmail(), employee.getFullName());
		}
		System.out.format("+----+---------------------------+-----------------------+%n");
	}

//	Question 3. Danh sách Manager của các project
	public void getAllManagers() throws ClassNotFoundException, SQLException {
		List<Manager> lisManagers = userController.getAllManagers();

		System.out.println("Danh sách Manager của các project: ");
		String leftAlignFormat = "| %-2d | %-25s | %-21s |%n";
		System.out.format("+----+---------------------------+-----------------------+%n");
		System.out.format("|ID  | Email                     |   FullName            |%n");
		System.out.format("+----+---------------------------+-----------------------+%n");

		for (Manager manager : lisManagers) {
			System.out.format(leftAlignFormat, manager.getId(), manager.getEmail(), manager.getFullName());
		}
		System.out.format("+----+---------------------------+-----------------------+%n");

	}

//	Question 4. Login
	public void login() throws ClassNotFoundException, SQLException {
		System.out.println("Mời bạn nhập vào Email: ");
		String email = ScannerUtils.inputEmail();
		System.out.println("Mời bạn nhập vào Password: ");
		String password = ScannerUtils.inputPassword();

		User user = userController.login(email, password);
		if (user == null) {
			System.out.println("Email hoặc mật khẩu không chính xác!");
		} else {
			System.out.println("===== ĐĂNG NHẬP THÀNH CÔNG =====");
			System.out.println("Chào mừng " + user.getFullName());

			switch (user.getRole().toString()) {
			case "MANAGER":
				Manager manager = (Manager) user;
				System.out.println("Role: MANAGER");
				System.out.println("Số năm kinh nghiệm quản lý: " + manager.getExpInYear());
				break;

			case "EMPLOYEE":
				Employee employee = (Employee) user;
				System.out.println("Role: EMPLOYEE");
				System.out.println("Kỹ năng chuyên môn: " + employee.getPro_Skill());
				break;

			default:
				System.out.println("Không xác định được vai trò người dùng.");
			}
		}
	}

}
