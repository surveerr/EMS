package com.technova.ems.service;

import com.technova.ems.model.Employee;
import com.technova.ems.util.MasterData;

/**
 * Generates business reports from the latest in-memory employee data (Section 7).
 */
public class ReportService {

    private final EmployeeService employeeService;

    public ReportService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void printStatusCounts() {
        Employee[] all = employeeService.getAllEmployees();
        if (all.length == 0) {
            System.out.println(" [INFO] No employee data is available to report.");
            return;
        }
        int active = 0, inactive = 0, suspended = 0;
        for (Employee e : all) {
            switch (e.getStatus()) {
                case "Active": active++; break;
                case "Inactive": inactive++; break;
                case "Suspended": suspended++; break;
                default: break;
            }
        }
        System.out.println("\n --- Employee Status Report ---");
        System.out.println(" Total Employees    : " + all.length);
        System.out.println(" Active Employees   : " + active);
        System.out.println(" Inactive Employees : " + inactive);
        System.out.println(" Suspended Employees: " + suspended);
    }

    public void printDepartmentWiseCounts() {
        Employee[] all = employeeService.getAllEmployees();
        if (all.length == 0) {
            System.out.println(" [INFO] No employee data is available to report.");
            return;
        }
        System.out.println("\n --- Department-wise Employee Count ---");
        for (int i = 0; i < MasterData.DEPARTMENT_IDS.length; i++) {
            int deptCount = 0;
            for (Employee e : all) {
                if (e.getDepartmentId().equalsIgnoreCase(MasterData.DEPARTMENT_IDS[i])) deptCount++;
            }
            System.out.printf(" %-22s : %d%n", MasterData.DEPARTMENT_NAMES[i], deptCount);
        }
    }

    public void printEmployeeTypeWiseCounts() {
        Employee[] all = employeeService.getAllEmployees();
        if (all.length == 0) {
            System.out.println(" [INFO] No employee data is available to report.");
            return;
        }
        System.out.println("\n --- Employee Type-wise Count ---");
        for (int i = 0; i < MasterData.EMP_TYPE_IDS.length; i++) {
            int typeCount = 0;
            for (Employee e : all) {
                if (e.getEmployeeTypeId().equalsIgnoreCase(MasterData.EMP_TYPE_IDS[i])) typeCount++;
            }
            System.out.printf(" %-15s : %d%n", MasterData.EMP_TYPE_NAMES[i], typeCount);
        }
    }

    public void printSalaryReport() {
        Employee[] all = employeeService.getAllEmployees();
        if (all.length == 0) {
            System.out.println(" [INFO] No employee data is available to report.");
            return;
        }
        double highest = all[0].getSalary();
        double lowest = all[0].getSalary();
        double total = 0;
        for (Employee e : all) {
            if (e.getSalary() > highest) highest = e.getSalary();
            if (e.getSalary() < lowest) lowest = e.getSalary();
            total += e.getSalary();
        }
        double average = total / all.length;
        System.out.println("\n --- Salary Report ---");
        System.out.printf(" Highest Salary : %.2f%n", highest);
        System.out.printf(" Lowest Salary  : %.2f%n", lowest);
        System.out.printf(" Average Salary : %.2f%n", average);
    }
}
