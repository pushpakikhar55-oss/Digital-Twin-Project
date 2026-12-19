package com.setu.backend.repository;

import com.setu.backend.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

/**
 * Reference pattern for every repository in this project.
 * Extending MongoRepository gives you save(), findById(), findAll(),
 * delete(), etc. for free — no implementation needed.
 *
 * Add custom finder methods just by naming them correctly;
 * Spring Data builds the query from the method name automatically.
 */
public interface EmployeeRepository extends MongoRepository<Employee, String> {

    Optional<Employee> findByUsername(String username);

    java.util.List<Employee> findByFactoryId(String factoryId);

    java.util.List<Employee> findByRole(String role);
}
