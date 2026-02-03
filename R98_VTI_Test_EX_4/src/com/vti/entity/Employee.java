package com.vti.entity;

public class Employee extends User {
	private String pro_skill;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int id, String fullName, String email, String password, int projectId, Role role,
			String pro_skill) {
		super(id, fullName, email, password, projectId, role);
		this.pro_skill = pro_skill;
	}

	public String getPro_Skill() {
		return pro_skill;
	}

	public void setPro_Skill(String proSkill) {
		this.pro_skill = pro_skill;
	}

}