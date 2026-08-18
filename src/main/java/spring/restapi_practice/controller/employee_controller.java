package spring.restapi_practice.controller;

import org.springframework.web.bind.annotation.*;
import spring.restapi_practice.entity.Employee;
import spring.restapi_practice.entity.Employee;
import spring.restapi_practice.service.employe_service;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class employee_controller {
    employe_service serv;

    public employee_controller(employe_service serv) {
        this.serv = serv;
    }

    @PostMapping
    public String getdata(@RequestBody Employee emp1){

        return serv.insertdata(emp1);
    }

    @GetMapping(value="/view")
public List<Employee> finddata(){
        return serv.viewdata();
    }

    @GetMapping( "/{id}")
  public Optional<Employee> idfind(@PathVariable int id){
       return  serv.findid(id);
  }

  @GetMapping("/s/{department}")
  public List<Employee> finddepartment(@PathVariable String department){
        return serv.finddepartment(department);
  }



}
