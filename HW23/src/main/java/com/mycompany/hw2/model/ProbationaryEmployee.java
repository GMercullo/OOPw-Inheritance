package com.mycompany.hw2.model;

import java.util.Date;

public class ProbationaryEmployee extends EmployeeData {

    public ProbationaryEmployee(int employeeId, String firstName, String lastName, Date birthDate,
                                String address, String phoneNumber, String status, String position,
                                String supervisor, CompensationDetails compensation,
                                GovernmentDetails governmentDetails) {
        super(employeeId, firstName, lastName, birthDate, address, phoneNumber,
                status, position, supervisor, compensation, governmentDetails);
    }

    @Override
    public double calculateNetPay(double grossWage, double totalDeductions) {
        // Typically same as regular, but isolated for future changes
        CompensationDetails comp = getCompensation();
        double benefits = comp.getRiceSubsidy() + comp.getPhoneAllowance() + comp.getClothingAllowance();
        return grossWage - totalDeductions + benefits;
    }
}
