package com.mostafa.emp_crud.mapper;

import com.mostafa.emp_crud.dto.EmployeeDto;
import com.mostafa.emp_crud.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto mapToEmployeeDto(Employee employee)
    {
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    public static Employee maoToEmployee(EmployeeDto employeeDto)
    {
        return  new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }


}
