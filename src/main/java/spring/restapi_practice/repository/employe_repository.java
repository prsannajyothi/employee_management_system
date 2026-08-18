package spring.restapi_practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring.restapi_practice.entity.Employee;

import java.util.List;
import java.util.Optional;

@Repository
public interface employe_repository extends JpaRepository<Employee,Integer> {

  List<Employee> findBydepartment(String department);
}
