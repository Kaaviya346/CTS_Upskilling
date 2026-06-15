import java.util.Scanner;
class RecursiveFibonacci{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number:");
        int n=sc.nextInt();
        RecursiveFibonacci rf=new RecursiveFibonacci();
        System.out.println("Fibonacci of " + n + " is: " + rf.fibonacci(n));
    }

    public int fibonacci(int n) {
        if (n<=1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}