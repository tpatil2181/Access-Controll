package entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employee")
public class Employee {
	
//	String empId;
	
	
	
	@Id()
	@GeneratedValue(strategy= GenerationType.AUTO)
	private Integer empId;
	@Column(name="emp_typ")
	private Character empType;
	@Column(name="id_card_no")
	String identityCardNo;
	@Column(name="emp_name")
	private String empName;
	@Column(name="emp_dob")
	private Date dateOfBirth;
	@Column(name="emp_email")
	private String email;
	@Column(name="emp_desg")
	private String designation;
	@Column(name="emp_doj")
	private Date dateOfJoining;
	@Column(name="emp_salary")
	private Double salary;
	@Column(name="is_active")
	private Boolean isActive;
	
	
	
	public Employee(Integer empId, Character empType, String identityCardNo, String empName, Date dateOfBirth,
			String email, String designation, Date dateOfJoining, Double salary, Boolean isActive) {
		super();
		this.empId = empId;
		this.empType = empType;
		this.identityCardNo = identityCardNo;
		this.empName = empName;
		this.dateOfBirth = dateOfBirth;
		this.email = email;
		this.designation = designation;
		this.dateOfJoining = dateOfJoining;
		this.salary = salary;
		this.isActive = isActive;
	}



	public Integer getEmpId() {
		return empId;
	}



	public void setEmpId(Integer empId) {
		this.empId = empId;
	}



	public Character getEmpType() {
		return empType;
	}



	public void setEmpType(Character empType) {
		this.empType = empType;
	}



	public String getIdentityCardNo() {
		return identityCardNo;
	}



	public void setIdentityCardNo(String identityCardNo) {
		this.identityCardNo = identityCardNo;
	}



	public String getEmpName() {
		return empName;
	}



	public void setEmpName(String empName) {
		this.empName = empName;
	}



	public Date getDateOfBirth() {
		return dateOfBirth;
	}



	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getDesignation() {
		return designation;
	}



	public void setDesignation(String designation) {
		this.designation = designation;
	}



	public Date getDateOfJoining() {
		return dateOfJoining;
	}



	public void setDateOfJoining(Date dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}



	public Double getSalary() {
		return salary;
	}



	public void setSalary(Double salary) {
		this.salary = salary;
	}



	public Boolean getIsActive() {
		return isActive;
	}



	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
	
	
	
	
	
	
	
	

}
