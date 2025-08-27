21
package prelim.exam;

import java.util.Scanner;

public class PrelimExam {

    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter hourly wage: ");
        float wage = input.nextFloat();
        
        System.out.print("Enter hours work: ");
        float work = input.nextFloat();
        
        float total = wage * work;
        
        System.out.printf("\nTotal daily pay %.2f\n\n", total );
    }
    
}
