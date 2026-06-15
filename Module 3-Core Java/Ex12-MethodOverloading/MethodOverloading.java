import java.util.Scanner;
class MethodOverloading{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        MethodOverloading mo=new MethodOverloading();
        System.out.print("Enter first integer: ");
        int n1=sc.nextInt();
        System.out.print("Enter second integer: ");
        int n2=sc.nextInt();
        System.out.print("Enter third integer: ");
        int n3=sc.nextInt();
        System.out.print("Enter first double: ");
        double d1=sc.nextDouble(); 
        System.out.print("Enter second double: ");
        double d2=sc.nextDouble();

        System.out.println("Sum of two integers: " + mo.add(n1, n2));
        System.out.println("Sum of three integers: " + mo.add(n1, n2, n3));
        System.out.println("Sum of two doubles: " + mo.add(d1, d2));
    }
    public int add(int a, int b){
        return a+b;
    }
    public int add(int a, int b, int c){
        return a+b+c;
    }
    public double add(double a, double b){
        return a+b;
    }
}