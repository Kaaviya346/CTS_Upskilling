import java.util.Scanner;

class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}
public class CustomException{
   public static void main(String arg[]) throws Exception{
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age=sc.nextInt();
        try{
            if(age<18){
                throw new InvalidAgeException("Age must be 18 or above to register.");
            }
            System.out.println("You are eligible to register.");
        }
        catch(InvalidAgeException e){
            System.out.println("Error: "+e.getMessage());
        }
   }
}
