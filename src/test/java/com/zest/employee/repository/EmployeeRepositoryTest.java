package com.zest.employee.repository;

import com.zest.employee.entity.Employee;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testSaveEmployee() {
        Employee employee = new Employee();
        employee.setName("Rahul Patil");
        employee.setEmail("rahul.repo@gmail.com");
        employee.setDepartment("IT");
        employee.setPosition("Java Developer");
        employee.setSalary(350000.0);
        employee.setDateOfJoining(LocalDate.of(2026, 5, 14));

        Employee savedEmployee = employeeRepository.save(employee);

        assertNotNull(savedEmployee.getId());
        assertEquals("Rahul Patil", savedEmployee.getName());
    }

    @Test
    void testFindEmployeeById() {
        Employee employee = new Employee();
        employee.setName("Priya Sharma");
        employee.setEmail("priya.repo@gmail.com");
        employee.setDepartment("HR");
        employee.setPosition("HR Executive");
        employee.setSalary(300000.0);
        employee.setDateOfJoining(LocalDate.of(2026, 5, 10));

        Employee savedEmployee = employeeRepository.save(employee);

        Optional<Employee> foundEmployee = employeeRepository.findById(savedEmployee.getId());

        assertTrue(foundEmployee.isPresent());
        assertEquals("Priya Sharma", foundEmployee.get().getName());
    }
}