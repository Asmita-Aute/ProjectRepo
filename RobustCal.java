





import java.util.InputMismatchException;
import java.util.Scanner;
public class RobustCal {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        Boolean continueCalculation = true;
        System.out.println("WELCOME TO ROBUST CALCULATOR");
        
        while (continueCalculation)
        {
        try
        {
          System.out.println("Enter Operator(+,-,*,/):");
          char operator = sc.next().charAt(0);
          
          System.out.println("Enter Operand 1:");
          double num1 = sc.nextDouble();
          
          System.out.println("Enter Operand 2:");
          double num2 = sc.nextDouble();
          
          double result;
          
          switch (operator) 
          {
              case '+':
                System.out.println("ADDITION OPERATION");
                result = num1+num2;
                System.out.println("Addition of no.:"+num1+"+"+num2+"="+result);
                break;
                
              case '-':
                System.out.println("SUBTRACTION OPERATION");
                if (num1>num2) {
                    result = num1-num2;
                    System.out.println("Subtraction of no.:"+result);
                    }
                    
                else {
                    result = num2-num1;
                    System.out.println("Subtraction of no.:"+result);
                    }
                break;
                
              case '*':
                System.out.println("MULTIPLICATION OPERATION");
                result = num1*num2;
                System.out.println("Multiplication of no.:"+result);
                break;
                
              case '/':
                System.out.println("DIVISION OPERATION");
                if (num2 == 0){
                    throw new ArithmeticException("Division by zero is not allowed Invalid Operation.");
                    }
                else{
                    result = num1/num2;
                    System.out.println("Division of no.:"+result);
                    }
                break;
                    
              default:
                    System.out.println("INVALID OPERATOR");
                break;
              
            } //Closing Switch Case
            } //Closing try
            
            catch (InputMismatchException e)
            {
              System.out.println("Invalid input. Please enter valid numbers.");
              sc.next(); // Consume the invalid input to prevent infinite loop
            }
            catch (ArithmeticException e)
            {
              System.out.println("Error: " + e.getMessage());
            }
            
            System.out.println("perform another calculation(YES/NO)?");
            String choice = sc.next();
                if(!choice.equals("yes")){
                    continueCalculation=false;
                    }
                  
        }//Closing While Loop
        sc.close();
        System.out.println("THANK YOU");
        
      }
    }