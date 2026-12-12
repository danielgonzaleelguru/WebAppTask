/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.uniminuto.web.apps.task.webapptask;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author User
 */
public class ManagmentTimeIT {

    public ManagmentTimeIT() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    

    /**
     * Test of DifTime method, of class ManagmentTime.
     */
    @org.junit.jupiter.api.Test
    public void testDifTime() {
        System.out.println("DifTime");

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        try {
            Date fechaInicial = formato.parse("01/01/2026");
            Date fechaFinal = formato.parse("12/12/2026");

           
            ManagmentTime instance = new ManagmentTime();
            int expResult = 345;
            int result = instance.dateDifferent(fechaInicial, fechaFinal);
            System.out.println(result);
            assertEquals(expResult, result);
            // TODO review the generated test code and remove the default call to fail.
            //fail("The test case is a prototype.");
        } catch (ParseException ex) {
            System.getLogger(ManagmentTimeIT.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

}
