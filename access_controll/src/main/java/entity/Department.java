package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Department {
	
//	String deptId;
	
	@Id()
	@GeneratedValue(strategy= GenerationType.AUTO)
	private Integer deptId;
	@Column(name="dept_name")
	private String deptName;
	

}
