package com.setu.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * See docs/Security-Plan.md Section 2.2 — "Field-level filtering, not just
 * endpoint-level". A Manager fetching their factory's employee list should
 * see name/shift/task, but NEVER the salary field. Don't return the raw
 * Employee model from a Controller — map it to one of these DTOs first.
 *
 * Public: safe for any authenticated role to see about a colleague.
 */
@Data
@AllArgsConstructor
public class EmployeePublicDTO {
    private String id;
    private String name;
    private String role;
    private String factoryId;
    private String shift;
    private String station;
    private String task;
    private String profileImageUrl;
    // Deliberately no salary, no compliance details here.
}
