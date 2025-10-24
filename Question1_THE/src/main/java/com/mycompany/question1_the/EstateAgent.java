
package com.mycompany.question1_the;


public class EstateAgent implements iEstateAgent {
         //declaring variables
         double[] propertySales={800000,1500000,2000000,700000,1200000,1600000};// (Farrell, 2019).
         double propertysale1;
         double propertysale2;
         double[] totalSales={ propertysale1,propertysale2};

         //method to calculate the total property sales
         @Override
         public double EstateAgentSales(double[] propertySales){ //(Stack Overflow, 2014)
                  propertysale1=propertySales[0]+propertySales[1]+propertySales[2];
                  System.out.println(propertysale1);
                  propertysale2=propertySales[3]+propertySales[4]+propertySales[5];
                  System.out.println(propertysale2);
                  return 0;
               
         }
         //method to calculate the total commission sales
         @Override 
         public double EstateAgentCommission(double propertySales){
                   double commissionsale1=propertysale1/100*0.02;// (Farrell, 2019).
                   System.out.println(commissionsale1);
                   double commissionsale2=propertysale2/100*0.02;// (Farrell, 2019).
                   System.out.println(commissionsale2);
                   propertySales= propertysale1+propertysale2;
                   double commissionSales=propertySales/100*0.02;
                   System.out.println(commissionSales);
                  return 0;
         }
         //method to calculate the top agent
         @Override
         public int TopEstateAgent(double[] totalSales){// (Farrell, 2019).
                  if(totalSales[0]<totalSales[1]){
                           System.out.println("Top performing estate agent: Jane Doe");
                  }else{
                           System.out.println("Top performing estate agent: Joe Bloggs");
                           
                  }
                  return 0;
                  
         }
                  
}

         

 //Stack Overflow. (2014). saving and opening objects from a menu. [online] Available at: https://stackoverflow.com/questions/13356283/saving-and-opening-objects-from-a-menu [Accessed 22 Nov. 2023].
//Farrell, J. (2019). Java programming. Australia: Cengage Learning.\

‌   
     
