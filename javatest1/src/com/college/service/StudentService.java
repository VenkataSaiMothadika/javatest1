package com.college.service;

public class StudentService {

    public double calculateDiscountedFee(String department, double fee) {

        if (department.equalsIgnoreCase("IT")) {
            return fee * 0.90;
        }
        return fee;
    }
}
