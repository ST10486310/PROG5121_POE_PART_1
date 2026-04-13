/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.indefiniteactivity;
import javax.swing.JOptionPane;
/**
 *
 * @author lab_services_student
 */
public class WhileDefinition {
    
  public String mixedWords(){
    
      int count = 0;
      String sentence = "";
      
      while (count != 1) {
          
      sentence += JOptionPane.showInputDialog("Enter any word") + "";
      
      count = Integer.parseInt(
              JOptionPane.showInputDialog(
              "Select (1) to terminate or any integer to continue")
      );
          
      }
      
       return sentence;    
 }
}
