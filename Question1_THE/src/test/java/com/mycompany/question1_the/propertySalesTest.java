/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.question1_the;

import static com.mycompany.question1_the.propertySales.CalculateTotalCommission;
import static com.mycompany.question1_the.propertySales.CalculateTotalSales;
import static com.mycompany.question1_the.propertySales.janeCommission;
import static com.mycompany.question1_the.propertySales.janeTotal;
import static com.mycompany.question1_the.propertySales.joeCommission;
import static com.mycompany.question1_the.propertySales.joeTotal;
import static com.mycompany.question1_the.propertySales.topPerformer;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author User
 */
public class propertySalesTest {
         propertySales propertySales = new propertySales();
         public propertySalesTest() {
         }

        

         @Test
         public void testCalculateTotalSales() {
                             
                  double joeExpected = (800000+1500000+2000000);
                  CalculateTotalSales();
                  double joeActual =propertySales.joeTotal;
                  assertEquals(joeExpected,joeActual, 0.01);
                  
                  double janeExpected = (700000+1200000+1600000);
                  CalculateTotalSales();
                  double janeActual =propertySales.janeTotal;
                  assertEquals(janeExpected,janeActual, 0.01);
         }

         @Test
         public void testCalculateTotalCommission() {
                  
                  double joeExpected = (4300000/100*2);
                  CalculateTotalSales();
                  CalculateTotalCommission();
                  double joeActual =propertySales.joeCommission;
                  assertEquals(joeExpected,joeActual, 0.01);
                  
                  double janeExpected = (3500000/100*2);
                  CalculateTotalSales();
                  CalculateTotalCommission();
                  double janeActual =propertySales.janeCommission;
                  assertEquals(janeExpected,janeActual, 0.01);
                  
                  
         }

         @Test
         public void testTopAgent() {
                  
                  String expected ="Top performing estate agent: Joe Bloggs";
                  CalculateTotalSales();
                  CalculateTotalCommission();
                  propertySales.TopAgent();
                  ByteArrayOutputStream outContent = new ByteArrayOutputStream();
                  System.setOut(new PrintStream(outContent));
                  
                  String actual =topPerformer;
                  assertEquals(expected, actual);
         }
         
}
