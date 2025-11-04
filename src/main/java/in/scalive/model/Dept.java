package in.scalive.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "Depts")
public class Dept {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer id;
   private String name;
   @OneToMany(mappedBy = "dept", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
   private List<Emp> empList = new ArrayList<>();
   
   public Dept(String name) {
	this.name = name;
}
   public Dept(Integer id, String name, List<Emp> empList) {
	this.id = id;
	this.name = name;
	this.empList = empList;
   }
   public Dept() {
   }
   public Integer getId() {
	return id;
   }
   public void setId(Integer id) {
	this.id = id;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public List<Emp> getEmpList() {
	return empList;
   }
   public void setEmpList(List<Emp> empList) {
	this.empList = empList;
   }
   
//   new method add below
	public void addEmp(Emp e) {
		empList.add(e);
	}
	public void removeEmp(Emp e) {
		empList.remove(e);
	}
   
}
