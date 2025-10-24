
package com.mycompany.question2_the;


import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTextArea;
import javax.swing.JTextField;
//(Bro Code, 2020).


public class MyFrame extends JFrame implements ActionListener{

         private static final long serialVersionUID = 1L;

       
         private static JComboBox<String> combobox;
         private static JTextField namefield, propertyfield, commissionfield;
         private static JTextArea reporttextarea;
         static JMenuBar menubar;
         static JMenu file;
         static JMenu tools;
         //(Bro Code, 2020).
         
         static JMenuItem m1, m2, m3, m4;
    
         @SuppressWarnings("unchecked")
          public static void main(String[] args) {
                  
                  JLabel location = new JLabel("AGENT LOCATION:");
                  JLabel name = new JLabel("ESTATE AGENT NAME:");
                  JLabel price = new JLabel("PROPERTY PRICE:");
                  JLabel commission = new JLabel("COMMISSION PERCENTAGE:");
                  JLabel report = new JLabel("ESTATE AGENT REPORT:");
                  //(Bro Code, 2020).
                  
                  location.setBounds(10, 0, 250, 50);//set x and y position
                  name.setBounds(10, 0, 250, 150);//set x and y position
                  price.setBounds(10, 0, 250, 250);//set x and y position
                  commission.setBounds(10, 0, 250, 350);//set x and y position
                  report.setBounds(10, 0, 250, 450);//set x and y position
                  //(Bro Code, 2020).
                  
                  //creating a combobox
                  //alligning the combobox on specific positions
                  combobox = new JComboBox<>(new String[]{"Cape Town", "Durban", "Pretoria"});
                  combobox.setBounds(300, 10, 150, 25);               
                  
                   //creating text field for name, property price and commissionfile
                  //alligning the textfiels on specific positions
                  namefield = new JTextField();
                  namefield.setBounds(300, 60, 150, 25);                                   
                   propertyfield= new JTextField();
                   propertyfield.setBounds(300, 110,150,25);
                  commissionfield= new JTextField();
                  commissionfield.setBounds(300, 160, 150, 25);                
                  reporttextarea = new JTextArea();
                  reporttextarea.setBounds(300,200,150,25);
                  //(Bro Code, 2020).
                  
                  //creating labels for location, name, property price, commissionfileand report
                  location = new JLabel("AGENT LOCATION:");
                  name = new JLabel("ESTATE AGENT NAME:");
                  price = new JLabel("PROPERTY PRICE:");
                  commission = new JLabel("COMMISSION PERCENTAGE:");
                  report = new JLabel("ESTATE AGENT REPORT:");
                  //(Bro Code, 2020).
                  
                  //alligning the labels for location, name, property price, commissionfileand report
                  location.setBounds(10, 2, 250, 50);//set x and y position
                  name.setBounds(10, 0, 250, 150);//set x and y position
                  price.setBounds(10, 0, 250, 250);//set x and y position
                  commission.setBounds(10, 0, 250, 350);//set x and y position
                  report.setBounds(10, 0, 250, 450);//set x and y position
                  //(Bro Code, 2020).
                  
                  //creating a combobox
                  //alligning the combobox on specific positions
                  combobox = new JComboBox<>(new String[]{"Cape Town", "Durban", "Pretoria"});
                  combobox.setBounds(300, 10, 150, 25);
                  
                  //creating text field for name, property price and commissionfile
                  //alligning the textfiels on specific positions
                  namefield = new JTextField();
                  namefield.setBounds(300, 60, 150, 25);
                  
                   propertyfield= new JTextField();
                   propertyfield.setBounds(300, 110,150,25);
                   
                  commissionfield= new JTextField();
                  commissionfield.setBounds(300, 160, 150, 25);
                  
                  reporttextarea = new JTextArea();
                  reporttextarea.setBounds(300,200,150,25);
                //(Bro Code, 2020).
                
                  //create menubar
                  menubar = new JMenuBar();
                  //create items on menubar
                  file = new JMenu("File");//https://www.geeksforgeeks.org/java-swing-jmenubar/
                  tools = new JMenu("Tools");//(Bro Code, 2020).
                  //options displayed if you click on file or tool
                  m1 = new JMenuItem("Exit");
                  m2 = new JMenuItem("Process report");
                  m3 = new JMenuItem("Clear");
                  m4 = new JMenuItem("SaveReport");//(Bro Code, 2020).
                  //adding the options to their specific item (file/tool)
                  file.add(m1);
                  tools.add(m2);
                  tools.add(m3);
                  tools.add(m4);//(Bro Code, 2020).
                  //adding the items to the menubar
                  menubar .add(file);
                  menubar .add(tools);//(Bro Code, 2020).
                  
                 
                  
                  
                  MyFrame frame = new MyFrame(); //creates frame
                  frame.setVisible(true);//set frame visible
                  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//exit application
                  frame.setSize(500,500);//sets the size of frame (x,y)
                  frame.setResizable(false);//prevent form changing the size
                  frame.setTitle("Estate Agent Report");//title of frame
                  frame.setBackground(Color.gray);//colour of background
                 //coderanch, 2013)
                  // (Farrell, 2019).
                  frame.add(location); //location label is now visible on frame
                  frame.add(name); //name label is now visible on frame
                  frame.add(price); //price label is now visible on frame
                  frame.add(commission); //commissionlabel is now visible on frame
                  frame.add(report); //report label is now visible on frame
                  frame.add(combobox); //combobox is now visible on frame
                  frame.add(namefield); //namefield is now visible on frame
                  frame.add(propertyfield);//propertyfield ow visible on frame
                  frame.add(commissionfield); //commissionfieldis now visible on frame
                  frame.add(reporttextarea); //reporttextarea is now visible on frame
                  frame.setJMenuBar(menubar); // menubar is now visible on frame
                  //(Bro Code, 2020).
                  
          //when m1 (Exit menu) option is clicked it will exit the program    
          m1.addActionListener((ActionEvent e) -> {
                   System.exit(0);
                  });

        //when m2 (Process Report) option is clicked it will run the processReport() method
        m2.addActionListener((ActionEvent e) -> {
                 processReport();
                  });
        
        //when m3 (clear filed) option is clicked it will run the clearFields() method
        m3.addActionListener((ActionEvent e) -> {
                 clearFields();
                  });
        
        //when m4 (save report) option is clicked it will run the saveReport() method
        m4.addActionListener((ActionEvent e) -> {
                 saveReport();
                  });
    }
          //the following methods are setter and getter methods
         public static JComboBox<String> getCombobox() {
                  return combobox;
         }

         public static void setCombobox(JComboBox<String> combobox) {
                  MyFrame.combobox = combobox;
         }

         public static JTextField getNamefield() {
                  return namefield;
         }

         public static void setNamefield(JTextField namefield) {
                  MyFrame.namefield = namefield;
         }

         public static JTextField getPropertyfield() {
                  return propertyfield;
         }

         public  void setPropertyfield(JTextField propertyfield) {
                  MyFrame.propertyfield = propertyfield;
         }

         public static JTextField getCommissionfield() {
                  return commissionfield;
         }
         
         public static void setCommissionfield(JTextField commissionfield) {
                  MyFrame.commissionfield = commissionfield;
         }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == combobox) {
            System.out.println(combobox.getSelectedIndex());
        }
    }

    private static void processReport() {

        String agentLocation = combobox.getSelectedItem().toString(); //capture location of agent
        String agentName = namefield.getText(); //capture name of agent
        double propertyPrice = Double.parseDouble(propertyfield.getText()); //capture price of property sold by agent
        double commissionPercentage = Double.parseDouble(commissionfield.getText()); ////capture commission of property 
         // (Farrell, 2019).
        // Calculating the commission
        double commission = propertyPrice * (commissionPercentage / 100);

        // Putting the whole report in one string to display
        String report = "Agent Location: " + agentLocation + "\n"
                + "Estate Agent Name: " + agentName + "\n"
                + "Property Price: " + propertyPrice + "\n"
                + "Commission Percentage: " + commissionPercentage + "%\n"
                + "Commission: " + commission;

        reporttextarea.setText(report);// (Farrell, 2019).
    }
    
    
    private static void clearFields() {// (Farrell, 2019).
        // Reset the text field to null
        namefield.setText("");
        propertyfield.setText("");
        commissionfield.setText("");
        reporttextarea.setText("");
    }
    private static void saveReport() { 
        // Saving the data to a text file named report.txt
        Path path = Paths.get("C:\\Users\\User\\OneDrive\\Documents\\NetBeansProjects\\Question2_THE\\src\\main\\report.txt");// (Farrell, 2019).

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile()))) {//(Bro Code, 2020).
            writer.write(reporttextarea.getText());
        } catch (IOException ex) { // (Farrell, 2019).
        }
    }
      
        

         
}
//Farrell, J. (2019). Java programming. Australia: Cengage Learning.
//Bro Code (2020). Java GUI ☕ (NEW). [online] www.youtube.com. Available at: https://www.youtube.com/watch?v=Kmgo00avvEw.

‌
