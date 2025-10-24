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
public class IEstateAgentTest {
         
         public IEstateAgentTest() {
         }

         @Test
         public void testCalculateCommission() {
         }

         @Test
         public void testValidateData() {
         }

         public class IEstateAgentImpl implements IEstateAgent {

                  public double CalculateCommission(String propertyPrice, String agentCommission) {
                           return 0.0;
                  }

                  public boolean ValidateData(Data dataToValidate) {
                           return false;
                  }
         }
         
}
