package com.demo;

import com.demo.entity.Department;
import com.demo.entity.Employee;
import com.demo.repository.EmployeeRepository;
import com.demo.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;
    private Department department;

    @BeforeEach
    void setUp() {
        department = new Department(1L, "IT", "New York");
        employee = new Employee(1L, "John Doe", "john@example.com", 75000.0, department);
    }

    @Test
    void testSave() {
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        Employee savedEmployee = employeeService.save(employee);

        assertNotNull(savedEmployee);
        assertEquals("John Doe", savedEmployee.getName());
        verify(employeeRepository, times(1)).save(employee);
    }

    @Test
    void testGetAll() {
        when(employeeRepository.findAll()).thenReturn(Arrays.asList(employee));

        List<Employee> employees = employeeService.getAll();

        assertNotNull(employees);
        assertEquals(1, employees.size());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    void testGetById() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Optional<Employee> foundEmployee = employeeService.getById(1L);

        assertTrue(foundEmployee.isPresent());
        assertEquals("john@example.com", foundEmployee.get().getEmail());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    void testGetEmployeesWithDepartment() {
        when(employeeRepository.getEmployeesWithDepartment()).thenReturn(Arrays.asList(employee));

        List<Employee> joinedData = employeeService.getJoinedData();

        assertNotNull(joinedData);
        assertEquals(1, joinedData.size());
        assertNotNull(joinedData.get(0).getDepartment());
        assertEquals("IT", joinedData.get(0).getDepartment().getName());
        verify(employeeRepository, times(1)).getEmployeesWithDepartment();
    }
}
