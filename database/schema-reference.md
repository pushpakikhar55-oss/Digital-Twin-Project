# SETU — Database Schema Reference

11 collections. MongoDB doesn't enforce relationships between them (no foreign keys) — the Spring Boot Service layer is responsible for that discipline. Fields marked (ref) store another document's `_id` as a plain string.

## factories
```
_id, name, location, capacity
```

## employees
```
_id, name, username, passwordHash, role, factoryId (ref → factories),
shift, station, task, salary, joinedDate, phone, status, profileImageUrl,
compliance: { insuranceProvider, policyNo, coverage, insuranceExpiry, certExpiry }
```

## attendance
```
_id, employeeId (ref → employees), date, status, checkInTime, checkOutTime
```

## leaves
```
_id, employeeId (ref → employees), date, reason, approvedBy
```

## inventory
```
_id, factoryId (ref → factories), item, qty, unit, threshold
```

## transactions
```
_id, date, type (Import/Export/Sale), item, qty, unit, factoryId (ref → factories), party
```

## qualityBatches
```
_id, factoryId (ref → factories), batchNo, item, score, defects, status, date
```

## machines
```
_id, factoryId (ref → factories), name, status, lastServiced, nextDue, downtimeHoursThisMonth
```

## auditLogs
```
_id, actorEmployeeId (ref → employees), action, targetCollection, targetId, timestamp, details
```

## feedback
```
_id, employeeId (ref → employees, nullable if anonymous), message, category, status, createdAt
```

## notifications
```
_id, type, message, isRead, createdAt
```

---

See `backend/src/main/java/com/setu/backend/model/Employee.java` for how this maps to an actual Java class using Spring Data MongoDB's `@Document` annotation — every other collection above should follow that same pattern when you build its model class.
