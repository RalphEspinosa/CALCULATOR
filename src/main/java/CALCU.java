import java.util.*; 

public class CALCU{ 
    public static void main (String [] args){ 
        Scanner scan = new Scanner (System.in); 
        
        double first, second, result = 0; 
        int menu; 
        boolean operation = true;
        
        System.out.println("==CALCULATOR==");
        System.out.print("|| 1. Addition"); 
        System.out.print("|| 2. Subtraction"); 
        System.out.print("|| 3. Multiplication"); 
        System.out.println("|| 4. Division ||"); 
        System.out.println("Enter Operation (1-4): "); 
        menu = scan.nextInt(); 
        System.out.println("Enter First Number: "); 
        first = scan.nextDouble(); 
        System.out.println("Enter Second Number: "); 
        second = scan.nextDouble(); 
        
        switch(menu){ 
        case 1: 
        result = first+second; 
        break; 
        case 2: 
        result = first-second; 
        break; 
        case 3: 
        result = first*second; 
        break; 
        case 4: 
        if (second !=0) 
        result = first/second; 
        else { 
        System.out.println("Error. Nothing is divisible by 0, therefore it is undefined."); 
        operation = false; 
        } 
        break; 
        default: 
        System.out.println("Error. Input an appropriate choice again."); 
        operation = false; 
        } 
        if(operation) { 
        System.out.println("Result: " + result); 
        } 
    } 
}