package in.scalive.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.scalive.Repository.DpetRepository;
import in.scalive.model.Dept;
import in.scalive.model.Emp;

@Service
public class DeptService {
	@Autowired
    private DpetRepository repo;
	public Dept createDeptAndEmp(String dname,List<String>enames) {
		Dept dept=new Dept(dname);
		for(String str:enames) {
			Emp e=new Emp(str);
			dept.addEmp(e);
		}
		return repo.save(dept);
	}
    public List<Dept> getAllDept(){
    	return repo.findAll();
    }
    public void updateDeptName(Integer deptId,String newName) {
    	Dept dept=repo.findById(deptId).get();
        if(dept==null) {
        	System.out.println("No rec for dept "+deptId+" found");
        	return;
        }
        dept.setName(newName);
        repo.save(dept);
        System.out.println("Dept name updated");
    }
	
}
