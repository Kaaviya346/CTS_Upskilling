import java.util.Scanner;

public class Test {

    public int add(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Test t=new Test();
        System.out.print("Enter a number1: ");
        int n1 = sc.nextInt();
        System.out.print("Enter a number2: ");
        int n2 = sc.nextInt();
        int result = t.add(n1, n2);
        System.out.println("The sum is: " + result);
    }
}