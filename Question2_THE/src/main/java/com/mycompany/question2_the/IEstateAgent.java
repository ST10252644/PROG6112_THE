
package com.mycompany.question2_the;

import javax.xml.crypto.Data;

public interface IEstateAgent {
         double CalculateCommission(String propertyPrice, String agentCommission);
         boolean ValidateData(Data dataToValidate);
}
