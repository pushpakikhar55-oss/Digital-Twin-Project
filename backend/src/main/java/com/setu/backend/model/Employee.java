package com.setu.backend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Matches the "employees" collection from docs/Final-Modules.md.
 * This is the reference example for how every other model class
 * (Attendance, Inventory, QualityBatch, Machine, ...) should look:
 * a plain class, @Document to map it to a MongoDB collection,
 * @Id for the Mongo-generated _id, and Lombok's @Data to avoid
 * writing getters/setters by hand.
 */
@Document(collection = "employees")
@Data
public class Employee {

    @Id
    private String id;

    private String name;
    private String username;
    private String passwordHash;
    private String role;       // CEO | Manager | HR | Quality | Worker
    private String factoryId;  // null for CEO/HR (Head Office)
    private String shift;
    private String station;
    private String task;
    private Double salary;
    private String joinedDate;
    private String phone;
    private String status;         // Active | Deactivated
    private String profileImageUrl;

    private Compliance compliance;

    @Data
    public static class Compliance {
        private String insuranceProvider;
        private String policyNo;
        private Double coverage;
        private String insuranceExpiry;
        private String certExpiry;
    }
}
