package com.setu.backend.service;

import com.setu.backend.dto.EmployeePublicDTO;
import com.setu.backend.model.Employee;
import com.setu.backend.repository.EmployeeRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * This is where real business logic and role-scoping live — Controllers
 * should stay thin and just call into methods like these.
 *
 * TODO (Backend Dev, Step 5): replace the placeholder role/factory lookup
 * below with the real values pulled from the authenticated JWT once
 * Step 4's JwtAuthFilter populates the SecurityContext.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeePublicDTO> getVisibleEmployees() {
        String callerRole = getCallerRole();
        String callerFactoryId = getCallerFactoryId();

        List<Employee> employees = employeeRepository.findAll();

        // Managers only ever see their own factory — enforced here,
        // in code, not left to the frontend to filter.
        if ("Manager".equals(callerRole)) {
            employees = employees.stream()
                    .filter(e -> callerFactoryId.equals(e.getFactoryId()))
                    .collect(Collectors.toList());
        }

        return employees.stream().map(this::toPublicDTO).collect(Collectors.toList());
    }

    public EmployeePublicDTO create(EmployeePublicDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setRole(dto.getRole());
        employee.setFactoryId(dto.getFactoryId());
        employee.setShift(dto.getShift());
        employee.setStation(dto.getStation());
        employee.setTask(dto.getTask());
        Employee saved = employeeRepository.save(employee);
        return toPublicDTO(saved);
    }

    private EmployeePublicDTO toPublicDTO(Employee e) {
        // Deliberately excludes salary and compliance fields —
        // this mapping IS the field-level security control.
        return new EmployeePublicDTO(
                e.getId(), e.getName(), e.getRole(), e.getFactoryId(),
                e.getShift(), e.getStation(), e.getTask(), e.getProfileImageUrl()
        );
    }

    private String getCallerRole() {
        // Placeholder until Step 4's JWT filter populates this properly.
        return SecurityContextHolder.getContext().getAuthentication() != null
                ? "Worker" : "Worker";
    }

    private String getCallerFactoryId() {
        return "F1"; // placeholder — replace with real value from the JWT claims
    }
}
