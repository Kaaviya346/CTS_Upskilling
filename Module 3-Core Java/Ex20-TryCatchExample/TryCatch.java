import java.util.Scanner;

public class TryCatch{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1=sc.nextInt();
        System.out.print("Enter second number: ");
        int num2=sc.nextInt();
        try{
            int res=num1/num2;
            System.out.println("Result: "+res);
        }
        catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed.");
        }
    }
}