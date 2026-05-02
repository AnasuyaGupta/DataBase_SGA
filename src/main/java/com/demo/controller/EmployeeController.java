package com.demo.controller;

import com.demo.entity.Employee;
import com.demo.service.DepartmentService;
import com.demo.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    public EmployeeController(EmployeeService employeeService, DepartmentService departmentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAll());
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAll());
        return "add";
    }

    @PostMapping("/save")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("departments", departmentService.getAll());
            return "add";
        }

        try {
            employeeService.save(employee);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Email already exists!");
            model.addAttribute("departments", departmentService.getAll());
            return "add";
        }
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Optional<Employee> employee = employeeService.getById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            model.addAttribute("departments", departmentService.getAll());
            return "update";
        }
        return "redirect:/employees";
    }

    @PostMapping("/update")
    public String updateEmployee(@Valid @ModelAttribute("employee") Employee employee, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("departments", departmentService.getAll());
            return "update";
        }

        try {
            employeeService.save(employee);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Email already exists!");
            model.addAttribute("departments", departmentService.getAll());
            return "update";
        }
        return "redirect:/employees";
    }

    @GetMapping("/join")
    public String showJoinData(Model model) {
        model.addAttribute("employees", employeeService.getJoinedData());
        return "join";
    }
}
