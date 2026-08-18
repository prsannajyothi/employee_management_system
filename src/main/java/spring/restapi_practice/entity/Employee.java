package spring.restapi_practice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity

@Data
public class Employee {
    @Id
   // @GeneratedValue(strategy = GenerationType.AUTO)
     Integer emp_id ;
     String emp_name;
     String emp_email;
     BigDecimal emp_salary;
     String department;

     Long phone;


    public Employee() {
    }
}
