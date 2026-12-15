package com.flm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flm.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
/*@Query("select e from Employee e where e.empSal between ?1 and ?2")
	public abstract List<Employee> getAllEmployeesBetween(int intialSal,int finalSal);
@Query("select e from Employee e where e.empDesg=?1")
public abstract List<Employee> getAllEmployeesByDesg(String empDesg);*/


    public List<Employee> findByEmpSalBetween(int intialSal,int finalSal);
    public List<Employee> findByempDesg(String empDesg);


}
