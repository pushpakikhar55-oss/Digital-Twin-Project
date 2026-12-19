package com.setu.backend.controller;

import com.setu.backend.dto.EmployeePublicDTO;
import com.setu.backend.service.EmployeeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Reference pattern for EVERY controller in this project:
 *   - Controller only handles HTTP in/out — no business logic here,
 *     that belongs in the Service (see EmployeeService.java).
 *   - @PreAuthorize on each endpoint enforces RBAC on the backend —
 *     this is the real security boundary, not the React UI.
 *   - Return DTOs, never the raw MongoDB document (see docs/Security-Plan.md 2.2).
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CEO and HR can see everyone; a Manager only their own factory —
    // that factory-scoping logic lives in the Service, not here.
    @PreAuthorize("hasAnyRole('CEO','HR','Manager')")
    @GetMapping
    public List<EmployeePublicDTO> listEmployees() {
        return employeeService.getVisibleEmployees();
    }

    @PreAuthorize("hasAnyRole('CEO','HR')")
    @PostMapping
    public EmployeePublicDTO createEmployee(@RequestBody EmployeePublicDTO newEmployee) {
        return employeeService.create(newEmployee);
    }
}
