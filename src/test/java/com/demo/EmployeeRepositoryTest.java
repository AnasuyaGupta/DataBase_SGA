package com.demo;

import com.demo.entity.Department;
import com.demo.entity.Employee;
import com.demo.repository.DepartmentRepository;
import com.demo.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Test
    public void testSaveEmployee() {
        Department dept = new Department(null, "Finance", "London");
        departmentRepository.save(dept);

        Employee emp = new Employee(null, "Mark", "mark@example.com", 60000.0, dept);
        Employee savedEmp = employeeRepository.save(emp);

        assertThat(savedEmp.getId()).isGreaterThan(0);
        assertThat(savedEmp.getEmail()).isEqualTo("mark@example.com");
    }

    @Test
    public void testGetAll() {
        Department dept = new Department(null, "Finance", "London");
        departmentRepository.save(dept);

        Employee emp1 = new Employee(null, "Mark", "mark1@example.com", 60000.0, dept);
        Employee emp2 = new Employee(null, "John", "john2@example.com", 65000.0, dept);
        employeeRepository.save(emp1);
        employeeRepository.save(emp2);

        List<Employee> employeeList = employeeRepository.findAll();

        assertThat(employeeList.size()).isGreaterThanOrEqualTo(2);
    }

    @Test
    public void testGetById() {
        Department dept = new Department(null, "Finance", "London");
        departmentRepository.save(dept);

        Employee emp = new Employee(null, "Mark", "mark3@example.com", 60000.0, dept);
        employeeRepository.save(emp);

        Optional<Employee> foundEmp = employeeRepository.findById(emp.getId());

        assertThat(foundEmp.isPresent()).isTrue();
        assertThat(foundEmp.get().getName()).isEqualTo("Mark");
    }

    @Test
    public void testGetEmployeesWithDepartment() {
        Department dept = new Department(null, "Finance", "London");
        departmentRepository.save(dept);

        Employee emp = new Employee(null, "Mark", "mark4@example.com", 60000.0, dept);
        employeeRepository.save(emp);

        List<Employee> joinedList = employeeRepository.getEmployeesWithDepartment();

        assertThat(joinedList).isNotEmpty();
        assertThat(joinedList.get(0).getDepartment()).isNotNull();
        assertThat(joinedList.get(0).getDepartment().getName()).isEqualTo("Finance");
    }
}
