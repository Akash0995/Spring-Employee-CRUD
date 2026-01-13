package com.mostafa.emp_crud.repository;

import com.mostafa.emp_crud.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
 public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
