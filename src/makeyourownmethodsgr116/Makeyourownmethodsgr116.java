/*Contributor 22 feb make your own method
There are 2 major parts to a method .
the header which gives you all the info about the method and then between
{} the code itself.

let us look at the header first. there are a number of parts that make up the 
header.

1.public/private/protected
2. static/ non static
3. void / non void (if non void then will need a data return type)
4. the name of the method.
5. the parameters of the method if any.


There are 4 types of methods that you will create GSB(c)
1.NINO (Nothing in Nothing out)
2. NISO (Nothing in something out)
3. SINO (Something in nothing out)
4. SISO (something in something out)

 */
package makeyourownmethodsgr116;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Makeyourownmethodsgr116 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    //  String name  = JOptionPane.showInputDialog("Enter the name"); //non-static
    //  int len = name.length();
    // name is a global variable 
      // if i want to use a method i need to call it.
      
      //NINO
      drawsquare();
      
      //NISO
      int number = 0;
      number = lottonum () ;
        System.out.println("The lotto number is " + number);
      
      //SINO
      String name  = JOptionPane.showInputDialog("Enter the name"); //non-static
     initials(name);
      
      //SISO
        String surname= JOptionPane.showInputDialog("Enter the surname");
        String sn= "";
      sn = stunum (surname);
        System.out.println(sn);
      
    }
  // this is where you will write your own methods  
    // NINO Nothing in NOthing out Draw a square of stars with 4 stars on a side
   public static void drawsquare ()
   {
       for (int i = 1; i <=4; i++) {
           System.out.println("****");
       }
   }

//NISO
   //generate a random num from 1 and 59 typed
public static int lottonum ()
{
int num = 0;// Local variable 
num = (int)(Math.random()*58 + 1);
return num;
}  
   
   
   //SINO
// TAke the users entered first name and print thier initial
public static void initials (String fn)
        // parameter instantiates a local variable for input
{
   char init = ' ';
   init = fn.charAt(0);
    JOptionPane.showMessageDialog(null,"Your initial is "+ init);
}  
   
   //SISO
   //SISO eg: create a student number on the following format 
// which must be returned to the main method
//sssnnn2021
//sss = first 3 letters of surname nnn= random num between 100 to 999.21 is the year
   public static String stunum (String sur)
   {
       String let3= "";
       int num =0;
       String snum = "";
       let3 = sur.substring(0,3);
       num = (int) ( Math.random()*899 + 100);
       snum = let3 + num + "2021";
       return snum;
   }
           }