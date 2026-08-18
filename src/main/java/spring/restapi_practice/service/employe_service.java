package spring.restapi_practice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;
import spring.restapi_practice.entity.Employee;
//import spring.restapi_practice.entity.Employee;
import spring.restapi_practice.repository.employe_repository;

import java.util.List;
import java.util.Optional;

@Service
public class employe_service {

    employe_repository repo;

    public employe_service(employe_repository repo) {
        this.repo = repo;
    }

    public String insertdata(Employee emp){

//        employee emp = new employee();
//        emp.setEmp_name("prasanna");
//        emp.setEmp_email("prasu@gmail.com");
//    emp.setEmp_salary(20000);
//    emp.setPhone(788999090);
//    emp.setDepartment("10");

   repo.save(emp);
    return "employee record saved ";
    }


    public List<Employee> viewdata(){
        return repo.findAll();
    }

    public Optional<Employee> findid(Integer id){
        return repo.findById(id);
    }

    public List<Employee> finddepartment(String deptt){

        return repo.findBydepartment(deptt);

    }



}
