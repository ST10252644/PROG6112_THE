/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.question2_the;

import javax.xml.crypto.Data;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author User
 */
public class EstateAgentTest {
         
         public EstateAgentTest() {
         }

         @Test
         public void testCalculateCommission_CalculatedSuccessfully() {
                  EstateAgent estateAgent = new EstateAgent();
                  
                  String propertyPrice="1000000";
                  String agentCommission="5";
                  double actual = estateAgent.CalculateCommission(propertyPrice, agentCommission);
                  //calculation ((5/100)*1000000)=50000
                  assertEquals(50000,actual, 0.01);
         }
         @Test
         public void testCalculateCommission_CalculatedUnSuccessfully() {
                  EstateAgent estateAgent = new EstateAgent();
                  
                  String propertyPrice="1000000";
                  String agentCommission="5";
                  double actual = estateAgent.CalculateCommission(propertyPrice, agentCommission);
                  double expected= ((5+1000000)/100);
                  assertFalse(actual==expected);
         }

         @Test
         public void testValidateData() {
                  EstateAgent estateAgent = new EstateAgent();
                  Data dataToValidate = null;
                  estateAgent.ValidateData(dataToValidate);
                  estateAgent.property=1234;
                  
                  
                  boolean valid = estateAgent.ValidateData(dataToValidate);
                  assertTrue(valid);
                  
                  
         }
         
}
