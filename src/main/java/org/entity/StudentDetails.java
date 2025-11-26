package org.entity;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
@Table(name = "Student_Details")
@Entity
public class StudentDetails 
{
	@Id  @Column(name = "student_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int studentId;
	
	@Column(name = "student_name",nullable = false)
    private String studentName;
	
	@Column(name = "student_age",nullable = false)
    private int studentAge;
	
	@Column(name = "student_emailId",nullable = false,unique = true)
    private String studentEmailId;
	
	@Column(name = "student_gender",nullable = false)
    private String studentGender;
	
	@Column(name = "student_password",nullable = false)
    private String studentPassword;
	
	@Column(name = "student_mobileNumber",nullable = false,unique = true)
    private long studentMobileNumber;
	
	@Column(name = "student_yearOfPass",nullable = false)
    private Date yearOfPass;
	
	@Column(name = "student_dateOfBirth",nullable = false)
    private Date dateOfBirth;
	
	@Column(name = "student_stream",nullable = false)
    private String stream;
	
	@Column(name = "student_degree",nullable = false)
    private String degree;
	
	@Column(name = "student_percentage",nullable = false)
    private double percentage;
	
	@Column(name = "student_address",nullable = false)
    private String address;
    
    public StudentDetails() {}

	public StudentDetails(int studentId, String studentName, int studentAge, String studentEmailId,
			String studentGender, String studentPassword, long studentMobileNumber, Date yearOfPass, Date dateOfBirth,
			String stream, String degree, double percentage, String address) 
	{


		this.studentId = studentId;
		this.studentName = studentName;
		this.studentAge = studentAge;
		this.studentEmailId = studentEmailId;
		this.studentGender = studentGender;
		this.studentPassword = studentPassword;
		this.studentMobileNumber = studentMobileNumber;
		this.yearOfPass = yearOfPass;
		this.dateOfBirth = dateOfBirth;
		this.stream = stream;
		this.degree = degree;
		this.percentage = percentage;
		this.address = address;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getStudentAge() {
		return studentAge;
	}

	public void setStudentAge(int studentAge) {
		this.studentAge = studentAge;
	}

	public String getStudentEmailId() {
		return studentEmailId;
	}

	public void setStudentEmailId(String studentEmailId) {
		this.studentEmailId = studentEmailId;
	}

	public String getStudentGender() {
		return studentGender;
	}

	public void setStudentGender(String studentGender) {
		this.studentGender = studentGender;
	}

	public String getStudentPassword() {
		return studentPassword;
	}

	public void setStudentPassword(String studentPassword) {
		this.studentPassword = studentPassword;
	}

	public long getStudentMobileNumber() {
		return studentMobileNumber;
	}

	public void setStudentMobileNumber(long studentMobileNumber) {
		this.studentMobileNumber = studentMobileNumber;
	}

	public Date getYearOfPass() {
		return yearOfPass;
	}

	public void setYearOfPass(Date yearOfPass) {
		this.yearOfPass = yearOfPass;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getStream() {
		return stream;
	}

	public void setStream(String stream) {
		this.stream = stream;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() 
	{
		return "StudentDetails [studentId=" + studentId + ", studentName=" + studentName + ", studentAge=" + studentAge
				+ ", studentEmailId=" + studentEmailId + ", studentGender=" + studentGender + ", studentPassword="
				+ studentPassword + ", studentMobileNumber=" + studentMobileNumber + ", yearOfPass=" + yearOfPass
				+ ", dateOfBirth=" + dateOfBirth + ", stream=" + stream + ", degree=" + degree + ", percentage="
				+ percentage + ", address=" + address + "]";
	}
	
	
 
}
