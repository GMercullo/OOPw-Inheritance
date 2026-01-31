package com.mycompany.hw2.model;

// Author: gmmercullo

import java.util.Date;

public abstract class EmployeeData {

    // Employee's unique ID
    private int employeeId;

    // Basic personal details
    private String firstName;
    private String lastName;
    private Date birthDate;
    private String address;
    private String phoneNumber;

    // Employment-related details
    private String status;           // Employment status (e.g., Regular, Probationary)
    private String position;         // Job position or title
    private String supervisor;       // Immediate supervisor's name

    // Grouped details for compensation and government info
    private CompensationDetails compensation;
    private GovernmentDetails governmentDetails;


    // Constructor to initialize all employee data
    public EmployeeData(
            int employeeId, String firstName, String lastName, Date birthDate, String address, String phoneNumber, String status, String position, String departmentSupervisor, CompensationDetails compensation, GovernmentDetails governmentDetails) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.position = position;
        this.supervisor = departmentSupervisor;
        this.compensation = compensation;
        this.governmentDetails = governmentDetails;
    }

    // Getters for accessing employee information
    public int getEmployeeId() { return employeeId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    // Returns the full name by combining first and last names
    public String getFullName() { return firstName + " " + lastName; }

    public Date getBirthDate() { return birthDate; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getStatus() { return status; }
    public String getPosition() { return position; }
    public String getSupervisor() { return supervisor; }

    // Returns the employee's compensation information
    public CompensationDetails getCompensation() { return compensation; }

    // Returns the employee's government identification numbers
    public GovernmentDetails getGovernmentDetails() { return governmentDetails; }

    // Setters for updating employee information with basic validation

    public void setFirstName(String firstName) {
        if (firstName != null && !firstName.trim().isEmpty()) {
            this.firstName = firstName;
        }
    }

    public void setLastName(String lastName) {
        if (lastName != null && !lastName.trim().isEmpty()) {
            this.lastName = lastName;
        }
    }

    public void setBirthDate(Date birthDate) {
        if (birthDate != null) {
            this.birthDate = birthDate;
        }
    }

    public void setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address;
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            this.phoneNumber = phoneNumber;
        }
    }

    public void setStatus(String status) {
        if (status != null && !status.trim().isEmpty()) {
            this.status = status;
        }
    }

    public void setPosition(String position) {
        if (position != null && !position.trim().isEmpty()) {
            this.position = position;
        }
    }

    public void setSupervisor(String supervisor) {
        if (supervisor != null && !supervisor.trim().isEmpty()) {
            this.supervisor = supervisor;
        }
    }

    public void setCompensation(CompensationDetails compensation) {
        if (compensation != null) {
            this.compensation = compensation;
        }
    }

    public void setGovernmentDetails(GovernmentDetails governmentDetails) {
        if (governmentDetails != null) {
            this.governmentDetails = governmentDetails;
        }
    }


    public double calculateNetPay(double regularHours, double overtimeHours) {
        double hourlyRate = GrossWage.calculateHourlyRate(this.compensation.getBasicSalary());
        double gross = GrossWage.calculateGross(hourlyRate, regularHours, overtimeHours);

        double sss = Deductions.calculateSSS(gross);
        double philHealth = Deductions.calculatePhilHealth(gross);
        double pagIbig = Deductions.calculatePagIbig(gross);
        double tax = Deductions.calculateWithholdingTax(gross, hourlyRate);

        // Add benefits from compensation details
        return gross - (sss + philHealth + pagIbig + tax)
                + compensation.getRiceSubsidy()
                + compensation.getPhoneAllowance()
                + compensation.getClothingAllowance();
    }


}