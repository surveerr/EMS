package com.technova.ems.service;

import com.technova.ems.exception.DuplicateEmployeeException;
import com.technova.ems.exception.EmployeeNotFoundException;
import com.technova.ems.exception.StorageFullException;
import com.technova.ems.model.Employee;
import com.technova.ems.util.MasterData;

/**
 * Implements FR-005 to FR-010: registration, search, view, update, removal
 * and category-based daily work, backed by a fixed-size in-memory array
 * (Section 3.1 — Arrays only, no Collections Framework).
 */
public class EmployeeService {

    private static final int MAX_EMPLOYEES = 100;

    private final Employee[] employees;
    private int count;
    private int idSequence;

    public EmployeeService() {
        this.employees = new Employee[MAX_EMPLOYEES];
        this.count = 0;
        this.idSequence = 0;
    }

    /** Generates a unique, system-generated Employee ID, e.g. EMP001 (FR-005). */
    private String generateEmployeeId() {
        idSequence++;
        return String.format("EMP%03d", idSequence);
    }

    public boolean isFull() {
        return count >= MAX_EMPLOYEES;
    }

    public int getCount() {
        return count;
    }

    /**
     * Registers a new employee. The caller is responsible for collecting and
     * validating raw input; this method performs the storage-level checks.
     */
    public Employee registerEmployee(String name, int age, String gender, String email,
                                      String mobile, String departmentId, String employeeTypeId,
                                      double salary, String joiningDate, String status)
            throws StorageFullException, DuplicateEmployeeException {

        if (isFull()) {
            throw new StorageFullException("Employee storage capacity (" + MAX_EMPLOYEES + ") reached. Cannot register more employees.");
        }
        if (findByEmail(email) != null) {
            throw new DuplicateEmployeeException("An employee with email '" + email + "' already exists.");
        }
        if (findByMobile(mobile) != null) {
            throw new DuplicateEmployeeException("An employee with mobile number '" + mobile + "' already exists.");
        }

        String id = generateEmployeeId();
        Employee employee = new Employee(id, name, age, gender, email, mobile,
                departmentId, employeeTypeId, salary, joiningDate, status);
        employees[count] = employee;
        count++;
        return employee;
    }

    public Employee findById(String employeeId) {
        if (employeeId == null) return null;
        for (int i = 0; i < count; i++) {
            if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId.trim())) {
                return employees[i];
            }
        }
        return null;
    }

    public Employee findByEmail(String email) {
        if (email == null) return null;
        for (int i = 0; i < count; i++) {
            if (employees[i].getEmail().equalsIgnoreCase(email.trim())) {
                return employees[i];
            }
        }
        return null;
    }

    public Employee findByMobile(String mobile) {
        if (mobile == null) return null;
        for (int i = 0; i < count; i++) {
            if (employees[i].getMobile().equals(mobile.trim())) {
                return employees[i];
            }
        }
        return null;
    }

    /** Returns all employees whose name contains the given text (case-insensitive). */
    public Employee[] findByName(String name) {
        int matches = 0;
        for (int i = 0; i < count; i++) {
            if (employees[i].getName().toLowerCase().contains(name.trim().toLowerCase())) matches++;
        }
        Employee[] result = new Employee[matches];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (employees[i].getName().toLowerCase().contains(name.trim().toLowerCase())) {
                result[idx++] = employees[i];
            }
        }
        return result;
    }

    public Employee getById(String employeeId) throws EmployeeNotFoundException {
        Employee e = findById(employeeId);
        if (e == null) {
            throw new EmployeeNotFoundException("No employee found with ID '" + employeeId + "'.");
        }
        return e;
    }

    /** Updates only the editable fields (FR-008); ID and Joining Date are immutable. */
    public void updateEmployee(String employeeId, String email, String mobile,
                                String departmentId, double salary, String status)
            throws EmployeeNotFoundException {
        Employee e = getById(employeeId);
        e.setEmail(email);
        e.setMobile(mobile);
        e.setDepartmentId(departmentId);
        e.setSalary(salary);
        e.setStatus(status);
    }

    /** Removes the given employee, shifting subsequent elements left (FR-009). */
    public void removeEmployee(String employeeId) throws EmployeeNotFoundException {
        int index = -1;
        for (int i = 0; i < count; i++) {
            if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId.trim())) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new EmployeeNotFoundException("No employee found with ID '" + employeeId + "'.");
        }
        for (int i = index; i < count - 1; i++) {
            employees[i] = employees[i + 1];
        }
        employees[count - 1] = null;
        count--;
    }

    /** Returns representative daily responsibilities for an employee's category (FR-010). */
    public String getDailyWork(Employee employee) {
        String type = MasterData.getEmployeeTypeName(employee.getEmployeeTypeId());
        switch (type) {
            case "Developer":
                return "Develop features, fix defects, review code.";
            case "Tester":
                return "Prepare test cases, execute tests, report defects.";
            case "HR Executive":
                return "Conduct interviews, manage records, coordinate onboarding.";
            case "Manager":
                return "Allocate tasks, monitor progress, review team performance.";
            default:
                return "No responsibilities defined for this employee category.";
        }
    }

    public Employee[] getAllEmployees() {
        Employee[] result = new Employee[count];
        System.arraycopy(employees, 0, result, 0, count);
        return result;
    }
}
