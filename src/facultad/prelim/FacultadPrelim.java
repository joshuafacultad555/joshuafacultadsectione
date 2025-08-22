
package facultad.prelim;
import java.util.Scanner;
import java.text.DecimalFormat;
        

public class FacultadPrelim {

   
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        
           System.out.println("Enter Hourly Wage: ");
           double hourlywage = scanner.nextDouble();
           
           System.out.println("Enter Hours Worked");
           double hoursworked = scanner.nextDouble();
        
           double totalPay = hourlywage * hoursworked;
           
           System.out.println("Total daily pay: " + df.format(totalPay));
           
           scanner.close();
    }
