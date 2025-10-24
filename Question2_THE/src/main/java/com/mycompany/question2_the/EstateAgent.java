
package com.mycompany.question2_the;

import javax.xml.crypto.Data;



public class EstateAgent implements IEstateAgent {
         //this method calculates the total commision
         @Override
         public double CalculateCommission(String propertyPrice, String agentCommission){
                  double propertyPrice1 = Double.parseDouble(propertyPrice);
                  double agentCommission1 =  Double.parseDouble(agentCommission);//(W3schools, 2019).
         return propertyPrice1 * (agentCommission1 / 100);
         }
                
          //this message validates if the correct prompts are typed in and displays messages if it is incorrect        
         double property;
         @Override
         public boolean ValidateData(Data dataToValidate){
                 boolean bool = true;
                if (MyFrame.getCombobox()==null) {
                           bool = false;
                           System.out.println("It cannot be empty.");
                }// (Farrell, 2019).
                dataToValidate=(Data) MyFrame.getNamefield();// (Farrell, 2019).
                if(dataToValidate==null) {
                         bool = false;
                         System.out.println("It cannot be empty");
                         
                }
                
                property = Double.parseDouble(MyFrame.getPropertyfield());// (Farrell, 2019).
                if(property<=0){
                         bool = false;// (Farrell, 2019).
                         System.out.println("Cannot be less than or equal to zero (0)");
                          
                         
                }
                double commission;
                commission = Double.parseDouble(MyFrame.getCommissionfield());// (Farrell, 2019).
                 if(commission<=0){
                         bool = false;// (Farrell, 2019).
                         System.out.println("Cannot be less than or equal to zero (0)");
              
                }
        
                return bool;  
         }     
         
}
//Farrell, J. (2019). Java programming. Australia: Cengage Learning.
//W3schools (2019). Java Tutorial. [online] W3schools.com. Available at: https://www.w3schools.com/java/default.asp.