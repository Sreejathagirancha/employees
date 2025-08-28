package com.capgemini.employee.controller;

import com.capgemini.employee.entity.Employee;
import com.capgemini.employee.service.EmployeeService;
import com.capgemini.employee.vo.EmployeeVO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // login.html
    }

    @PostMapping("/login")
    public String login(@RequestParam(name = "empId") int empId,
                        @RequestParam(name = "password") String password,
                        Model model) {
        EmployeeVO employee = employeeService.getEmployeeByEmpId(empId);

        if (employee == null) {
            model.addAttribute("error", "Employee ID not found");
            return "login";
        }

        if (employee.getFirstName().equals(password)) {
            model.addAttribute("employee", employee);
            return "dashboard";
        } else {
            model.addAttribute("error", "Invalid password");
            return "login";
        }
    }


    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee()); // fresh object with no empId
        return "create";
    }

    @PostMapping("/create")
    public String createEmployee(@ModelAttribute Employee employee, Model model) {
        // Force reset empId to ensure auto-generation
        employee.setEmpId(0); // ✅ This line is critical

        EmployeeVO created = employeeService.createEmployee(employee);
        model.addAttribute("employee", created);
        return "dashboard"; // or use redirect if needed
    }
    


    @GetMapping("/login/employees")
    public String fetchAllEmployees(Model model) {
        List<EmployeeVO> employees = employeeService.getAllEmployees();
        model.addAttribute("employees", employees);
        return "employeeList"; // You’ll need employeeList.html to render this
    }




}
