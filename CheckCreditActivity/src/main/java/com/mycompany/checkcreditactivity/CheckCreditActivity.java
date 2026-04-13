/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.checkcreditactivity;
import java.util.Scanner;
/**
 *
 * @author lab_services_student
 */
public class CheckCreditActivity {
    
    static String validate(double tv, double laptop, double microwave) {
    double total = tv + laptop + microwave;
    return total > 15000 ? "ERROR: Exceeds credit limit!" : "Approved";
    }

    static void test(String testName, double tv, double laptop, double microwave, String expected) {
    String result = validate(tv, laptop, microwave);
    System.out.println(testName + ": " + (result.equals(expected) ? "PASSED" : "FAILED"));
    }
    
    public static void main(String[] args) {
        
        System.out.println("--- Unit Tests ---");
        test("Test 1 - Approved",       3000, 5000, 2000, "Approved");
        test("Test 2 - Exceeds Limit",  8000, 5000, 3000, "ERROR: Exceeds credit limit!");
        test("Test 3 - Exact Limit",    5000, 5000, 5000, "Approved");
    }
        
    
}
