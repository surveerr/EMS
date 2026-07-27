package com.technova.ems.util;

/**
 * Predefined business master data (Section 8 of the BRS).
 * Stored as parallel arrays so new values can be appended later without
 * impacting existing functionality.
 */
public class MasterData {

    // ----- Department Master (8.1) -----
    public static final String[] DEPARTMENT_IDS   = { "D001", "D002", "D003", "D004" };
    public static final String[] DEPARTMENT_NAMES = {
            "Software Development", "Quality Assurance (QA)", "Human Resources (HR)", "Project Management"
    };

    // ----- Employee Type Master (8.2) -----
    public static final String[] EMP_TYPE_IDS   = { "ET001", "ET002", "ET003", "ET004" };
    public static final String[] EMP_TYPE_NAMES = { "Developer", "Tester", "HR Executive", "Manager" };

    // ----- Other Master Values (8.3) -----
    public static final String[] GENDERS = { "Male", "Female", "Other" };
    public static final String[] STATUSES = { "Active", "Inactive", "Suspended" };
    public static final String[] SEARCH_CRITERIA = {
            "Employee ID", "Employee Name", "Email Address", "Mobile Number"
    };

    public static String getDepartmentName(String id) {
        for (int i = 0; i < DEPARTMENT_IDS.length; i++) {
            if (DEPARTMENT_IDS[i].equalsIgnoreCase(id)) return DEPARTMENT_NAMES[i];
        }
        return "Unknown";
    }

    public static String getEmployeeTypeName(String id) {
        for (int i = 0; i < EMP_TYPE_IDS.length; i++) {
            if (EMP_TYPE_IDS[i].equalsIgnoreCase(id)) return EMP_TYPE_NAMES[i];
        }
        return "Unknown";
    }

    public static boolean isValidDepartment(String id) {
        for (String d : DEPARTMENT_IDS) if (d.equalsIgnoreCase(id)) return true;
        return false;
    }

    public static boolean isValidEmployeeType(String id) {
        for (String t : EMP_TYPE_IDS) if (t.equalsIgnoreCase(id)) return true;
        return false;
    }

    public static boolean isValidGender(String value) {
        for (String g : GENDERS) if (g.equalsIgnoreCase(value)) return true;
        return false;
    }

    public static boolean isValidStatus(String value) {
        for (String s : STATUSES) if (s.equalsIgnoreCase(value)) return true;
        return false;
    }

    /** Prints the Department Master as a reference table for the user. */
    public static void printDepartments() {
        System.out.println("  Department Master:");
        for (int i = 0; i < DEPARTMENT_IDS.length; i++) {
            System.out.printf("   %s - %s%n", DEPARTMENT_IDS[i], DEPARTMENT_NAMES[i]);
        }
    }

    /** Prints the Employee Type Master as a reference table for the user. */
    public static void printEmployeeTypes() {
        System.out.println("  Employee Type Master:");
        for (int i = 0; i < EMP_TYPE_IDS.length; i++) {
            System.out.printf("   %s - %s%n", EMP_TYPE_IDS[i], EMP_TYPE_NAMES[i]);
        }
    }

    public static void printGenders() {
        System.out.print("  Gender options: ");
        for (int i = 0; i < GENDERS.length; i++) {
            System.out.print(GENDERS[i] + (i < GENDERS.length - 1 ? ", " : "\n"));
        }
    }

    public static void printStatuses() {
        System.out.print("  Status options: ");
        for (int i = 0; i < STATUSES.length; i++) {
            System.out.print(STATUSES[i] + (i < STATUSES.length - 1 ? ", " : "\n"));
        }
    }
}
