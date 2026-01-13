package com.mostafa.emp_crud.service.impl;

import com.mostafa.emp_crud.dto.EmployeeDto;
import com.mostafa.emp_crud.entity.Employee;
import com.mostafa.emp_crud.exception.ResourceNotFoundException;
import com.mostafa.emp_crud.mapper.EmployeeMapper;
import com.mostafa.emp_crud.repository.EmployeeRepository;
import com.mostafa.emp_crud.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.maoToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeId(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(
                () -> new ResourceNotFoundException("Employee is not exists with given id :"+employeeId));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();

        return employees.stream().map((employee -> EmployeeMapper.mapToEmployeeDto(employee))).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
       Employee employee = employeeRepository.findById(employeeId).orElseThrow(
                () -> new ResourceNotFoundException("EmployeeId is not exist: "+employeeId)
        );
       employee.setFirstName(updatedEmployee.getFirstName());
       employee.setLastName(updatedEmployee.getLastName());
       employee.setEmail(updatedEmployee.getEmail());
       Employee upempobj = employeeRepository.save(employee);
       return EmployeeMapper.mapToEmployeeDto(upempobj);
    }

    @Override
    public void deleteEmployeeById(Long id) {
      Employee employee = employeeRepository.findById(id).orElseThrow(
              () -> new ResourceNotFoundException("EmployeeId is not exist: "+id)
      );
      employeeRepository.deleteById(id);
    }
}
