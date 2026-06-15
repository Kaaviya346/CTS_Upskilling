import java.util.Scanner;
class Precedence{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int result1 = a + b * c; // Multiplication has higher precedence than addition
        int result2 = (a + b) * c; // Parentheses change the order of evaluation

        System.out.println("Result of a + b * c: " + result1); 
        System.out.println("Result of (a + b) * c: " + result2); 
  
    }
}