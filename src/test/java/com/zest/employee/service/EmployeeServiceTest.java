package com.zest.employee.service;

import com.zest.employee.entity.Employee;
import com.zest.employee.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testCreateEmployee() {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("Rahul Patil");
        employee.setEmail("rahul.patil@gmail.com");
        employee.setDepartment("IT");
        employee.setPosition("Java Developer");
        employee.setSalary(350000.0);
        employee.setDateOfJoining(LocalDate.of(2026, 5, 14));

        when(employeeRepository.save(employee)).thenReturn(employee);

        Employee savedEmployee = employeeService.createEmployee(employee);

        assertNotNull(savedEmployee);
        assertEquals("Rahul Patil", savedEmployee.getName());
        assertEquals("IT", savedEmployee.getDepartment());
        verify(employeeRepository, times(1)).save(employee);
    }

    @Test
    void testGetEmployeeById() {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("Rahul Patil");
        employee.setEmail("rahul.patil@gmail.com");

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Rahul Patil", result.getName());
    }

    @Test
    void testGetAllEmployees() {
        Employee emp1 = new Employee();
        emp1.setId(1L);
        emp1.setName("Rahul Patil");

        Employee emp2 = new Employee();
        emp2.setId(2L);
        emp2.setName("Priya Sharma");

        Pageable pageable = PageRequest.of(0, 5, Sort.by("name").ascending());

        Page<Employee> employeePage = new PageImpl<>(
                Arrays.asList(emp1, emp2),
                pageable,
                2
        );

        when(employeeRepository.findAll(pageable)).thenReturn(employeePage);

        Page<Employee> result = employeeService.getAllEmployees(pageable);

        assertEquals(2, result.getTotalElements());
        assertEquals("Rahul Patil", result.getContent().get(0).getName());
    }

    @Test
    void testUpdateEmployee() {
        Employee existingEmployee = new Employee();
        existingEmployee.setId(1L);
        existingEmployee.setName("Rahul Patil");
        existingEmployee.setEmail("rahul.patil@gmail.com");
        existingEmployee.setDepartment("IT");

        Employee updatedEmployee = new Employee();
        updatedEmployee.setName("Rahul Patil");
        updatedEmployee.setEmail("rahul.patil@gmail.com");
        updatedEmployee.setDepartment("Development");
        updatedEmployee.setPosition("Backend Java Developer");
        updatedEmployee.setSalary(400000.0);
        updatedEmployee.setDateOfJoining(LocalDate.of(2026, 5, 14));

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(existingEmployee));
        when(employeeRepository.save(existingEmployee)).thenReturn(existingEmployee);

        Employee result = employeeService.updateEmployee(1L, updatedEmployee);

        assertEquals("Development", result.getDepartment());
        assertEquals("Backend Java Developer", result.getPosition());
        assertEquals(400000.0, result.getSalary());
    }

    @Test
    void testDeleteEmployee() {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("Rahul Patil");

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        String result = employeeService.deleteEmployee(1L);

        assertEquals("Employee deleted successfully", result);
        verify(employeeRepository, times(1)).delete(employee);
    }
}