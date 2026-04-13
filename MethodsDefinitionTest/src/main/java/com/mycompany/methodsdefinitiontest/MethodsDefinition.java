/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.methodsdefinitiontest;

/**
 *
 * @author lab_services_student
 */
public class MethodsDefinition {

    public static void main(String[] args) {
        
    public String checkName(String name) {
        if (name != null && !name.isEmpty()) {
            return "Success";
        }
        return "Failure";
    }

    public boolean checkAge(int birthYear) {
        int currentYear = 2026;
        int age = currentYear - birthYear;
        return age >= 18;
    }
}
    }

