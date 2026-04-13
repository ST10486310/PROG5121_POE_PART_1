/*

* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license

* Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template

*/

package com.mycompany.unittesting;
 
import org.junit.Test;

import static org.junit.Assert.*;
 
/**

*

* @author lab_services_student

*/

public class MethodsDefintionTest {

    public MethodsDefintionTest() {

    }
 
    /**

     * Test of checkName method, of class MethodsDefintion.

     */

    @Test

    public void testCheckName() {  

        String name = "Sienna no bro";

        MethodsDefintion instance = new MethodsDefintion();

        String expResult = "Success";

        var result = instance.checkName(name);

        assertEquals(expResult, result);


    }
 
    /**

     * Test of checkAge method, of class MethodsDefintion.

     */

    @Test

    public void testCheckAge() {

        int birthYear = 0;

        MethodsDefintion instance = new MethodsDefintion();

        boolean expResult = true;

        boolean result = instance.checkAge(birthYear);

        assertEquals(expResult, result);
 
        

    }

}
 