package tech.getarrays.employeemanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.getarrays.employeemanager.exception.UserNotFoundEXception;
import tech.getarrays.employeemanager.model.Employee;
import tech.getarrays.employeemanager.repo.EmployeeRepo;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService{
private final EmployeeRepo employeeRepo;

@Autowired
    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public Employee addEmployee(Employee employee){
    employee.setEmployeeCode(UUID.randomUUID().toString());
    return employeeRepo.save(employee);
    }

    public List<Employee> findAllEmployees(){
    return employeeRepo.findAll();
    }

    public Employee updateEmployee(Employee employee){
    return employeeRepo.save(employee);
    }

    public Employee findEmployeeById(Long id){
    return employeeRepo.findEmployeeById(id).orElseThrow(()-> new UserNotFoundEXception("User by id"+id+"was not found"));
    }

    public void deleteEmployee(Long id) {
        if (!employeeRepo.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        employeeRepo.deleteById(id);
    }
}
