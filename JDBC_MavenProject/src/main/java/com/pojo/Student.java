package com.pojo;

public class Student {

	private int stuId;
	private String firstName;
	private String lastName;

	private int rollNo;

	private String city;

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(int stuId, String firstName, String lastName, int rollNo, String city) {
		super();
		this.stuId = stuId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.rollNo = rollNo;
		this.city = city;
	}

	public int getStuId() {
		return stuId;
	}

	public void setStuId(int stuId) {
		this.stuId = stuId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "Student [stuId=" + stuId + ", firstName=" + firstName + ", lastName=" + lastName + ", rollNo=" + rollNo
				+ ", city=" + city + "]";
	}

}
