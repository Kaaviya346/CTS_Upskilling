import java.util.Scanner;
class Factorial{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to calculate its factorial: ");
        int n=sc.nextInt();
        Factorial f=new Factorial();
        long res=f.calculateFactorial(n);
        System.out.println("Factorial of " + n + " is: " + res);

    }
    public long calculateFactorial(int n){
        if(n<0){
            System.out.println("Error: Factorial is not for negative numbers.");
            return -1;
        }
        if(n==0||n==1){
            return 1;
        }
        long fact=1;
        for(int i=2;i<=n;i++){
            fact*=i;
        }
        return fact;
    }
}