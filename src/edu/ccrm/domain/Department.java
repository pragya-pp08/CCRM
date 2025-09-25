// Department.java
package edu.ccrm.domain;

public enum Department {
    COMPUTER_SCIENCE("CS", "Computer Science"),
    ELECTRICAL_ENGINEERING("EE", "Electrical Engineering"),
    BUSINESS_ADMINISTRATION("BA", "Business Administration");

    private final String code;
    private final String fullName;

    Department(String code, String fullName) {
        this.code = code;
        this.fullName = fullName;
    }

    public String getCode() {
        return code;
    }

    public String getFullName() {
        return fullName;
    }
}
