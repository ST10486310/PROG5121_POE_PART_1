/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.switchactivity2;
import javax.swing.JOptionPane;
/**
 *
 * @author lab_services_student
 */
public class SwitchActivity2 {

    public static void main(String[] args) {
        
        double num1 = Double.parseDouble(
       JOptionPane.showInputDialog("Enter the first double value"));
       
       double num2 = Double.parseDouble(
       JOptionPane.showInputDialog("Enter the second double value"));
             
       ArithematicDefinitions ad = ArithematicDefintions();
       
       String nemu = """
                     
                    Select an option below:
                    1. Addition
                    2. Subtraction
                    3. Multiplication
                    4. Division
                    5. Exit
                     """;
       
       int choice = Integer.parseInt(
               JOptionPane.showInputDialog(nemu));
       
       switch (choice) {
           
           case 1:
               JOptionPane.showMessageDialog(null,
                       "The sum is: " + ad.sum(num1, num2));
               break;
               
           case 2:
               JOptionPane.showMessageDialog(null,
                       "The difference is:" + ad.subtract(num1, num2));
               break;
       
       
       case 3:
        JOptionPane.showMessageDialog(null,
                       "The product is:" + ad.multiply(num1, num2));
               break;
       
       case 4:
    
         JOptionPane.showMessageDialog(null,
                       "The quotient is :" + ad.divide(num1, num2));
               break;
               
       case 5:
           JOptionPane.showMessageDialog(null,
                       "Thanks for using the app!!!");
           System.exit(0);
               break;
               
               
       default:  
           JOptionPane.showMessageDialog(null, 
                   "Incorrect option selected, follow instructions!!!");
}
       
    }
}
       
    
}
