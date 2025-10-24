

package com.mycompany.question1_the;




public class propertySales {
         //declaring Joe's variables
         public static double joeJan= 800000;
         public static double joeFeb= 1500000;
         public static double joeMar= 2000000;
         public static double joeTotal;
         public static double joeCommission;
         //declaring Jane's variables
         public static double janeJan= 700000;
         public static double janeFeb= 1200000;
         public static double janeMar= 1600000;
         public static double janeTotal;
         public static double janeCommission;
         
         public static void main(String[] args) {
                  //heading
                  System.out.println("ESTATE AGENTS SALES REPORT");
                  System.out.println("");
                  propertySalesArrays();
                  System.out.println("");
                  
                  //calling the CalculateTotalSales() method then printing the answers
                  CalculateTotalSales();
                  System.out.print("Total property sales for Joe Bloggs = R ");
                  System.out.println(joeTotal);
                  System.out.print("Total property sales for Jane Doe = R ");
                  System.out.println(janeTotal);
                  System.out.println("");
                  
                  //calling the CalculateTotalCommission( ) method then printing the answers
                  CalculateTotalCommission( );
                  System.out.print("Sales commission for Joe Bloggs = R ");
                  System.out.println(joeCommission);
                  System.out.print("Sales commission for Jane Doe = R ");
                  System.out.println(janeCommission);
                  System.out.println("");
                  //calling the TopAgent() method
                  TopAgent();
         }
         
         public static void propertySalesArrays() {
                  //declaring and assigning a two demensional array
                  String[][] propertySales = {{"                ",  "JAN           ", "FEB            ", "MAR"},
                                                            {"-----------------------------------------------------------------------"},
                                                            {"Joe Bloggs      ", "R ", Double. toString(joeJan) ,"    ", "R ", Double. toString(joeFeb),"    ", "R ", Double. toString(joeMar),},
                                                            {"Jane Doe        ", "R ", Double. toString(janeJan),"    ", "R ", Double. toString(janeFeb),"    ", "R ", Double. toString(janeMar)},};
                  //printing the array
                  for (String[] array : propertySales) {
                           for (String array1 : array) {
                                    System.out.print(array1);
                           }
                                System.out.println();
                  }
                  
         }
         //setter and getter methods
         public static void setJoeTotal(double joeTotal) {
                  propertySales.joeTotal = joeTotal;
         }

         public static void setJoeCommission(double joeCommission) {
                  propertySales.joeCommission = joeCommission;
         }

         public static void setJaneTotal(double janeTotal) {
                  propertySales.janeTotal = janeTotal;
         }

         public static void setJaneCommission(double janeCommission) {
                  propertySales.janeCommission = janeCommission;
         }
         //this method calculates the total sales made by joe and jane
        public static void CalculateTotalSales( ) {//(W3schools, 2019).
                  
                  joeTotal= propertySales.joeJan+propertySales.joeFeb+propertySales.joeMar;
                  
                  janeTotal= propertySales.janeJan+propertySales.janeFeb+propertySales.janeMar;
                  
                  
         }
        //this method calculates the total commission made by joe and jane
         public static void CalculateTotalCommission() {//(W3schools, 2019).
                  
                  joeCommission = joeTotal/100*2;
                  janeCommission= janeTotal/100*2;
            
                  
                  
         }
        //this method calculates the top agent between joe and jane and then displays it
         public static String topPerformer;//(W3schools, 2019).
         public static void TopAgent() {
                  double joeCommission1= joeCommission;
                  double janeCommission1= janeCommission;
                  
                  if(joeCommission1>janeCommission1){
                           topPerformer="Top performing estate agent: Joe Bloggs";
                           System.out.println(topPerformer);
                  }else if(joeCommission1<janeCommission1){
                           topPerformer="Top performing estate agent: Jane Doe";
                           System.out.println(topPerformer);
                  }else{
                           System.out.println("An error has accured");
                  }    
                  
                 
         }

                  
         



}
//W3schools (2019). Java Tutorial. [online] W3schools.com. Available at: https://www.w3schools.com/java/default.asp.

‌
//Farrell, J. (2019). Java programming. Australia: Cengage Learning.
//coderanch.com. (2013). How to set background color of javax.swing.Box in swing? (Swing / AWT / SWT forum at Coderanch). [online] Available at: https://coderanch.com/t/620000/java/set-background-color-javax-swing [Accessed 22 Nov. 2023].
