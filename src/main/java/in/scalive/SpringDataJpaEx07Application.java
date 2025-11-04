package in.scalive;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import in.scalive.model.Dept;
import in.scalive.service.DeptService;
@SpringBootApplication
public class SpringDataJpaEx07Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpaEx07Application.class, args);
		DeptService dserv=container.getBean(DeptService.class);
		List<String>enames=List.of("Akanksha","Ritika","Harsh");
		Dept dept=dserv.createDeptAndEmp("IT", enames);
		System.out.println("Department added");
		List<Dept>deptList=dserv.getAllDept();
		for(Dept d:deptList) {
			System.out.println("Dept name:"+d.getName());
			System.out.println("Emp in the dept:"+d.getEmpList());
		}
		dserv.updateDeptName(1, "AI");
	}
}
