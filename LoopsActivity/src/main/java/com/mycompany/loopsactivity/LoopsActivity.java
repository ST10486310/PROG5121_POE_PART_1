/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loopsactivity;
import java.util.Scanner;
/**
 *
 * @author lab_services_student
 */
public class LoopsActivity {

    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        
        
        for (int i = 0; i < 5; i++) {
           
            System.out.println("\nEnter an integer value: " + (i + 1) + ":");
            int num = sc.nextInt();
            
            //sum = sum + num; - Alternatively
            
            sum = sum + num;
            
        }
        
        double average = sum / 5.0; 
        
        System.out.println("The sum is:" + sum);
        System.out.println("The average is:" + average);
        
        if (sum % 2 == 0) {
           
            System.out.println("The sum is an even number!!!");
            
        } else {
            
            System.out.println("The sum is an odd number!!!");
        }
    }
    
    
}
