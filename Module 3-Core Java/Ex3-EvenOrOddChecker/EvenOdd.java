import java.util.Scanner;
class EvenOdd{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        EvenOdd eo=new EvenOdd();
        if(eo.isEven(n)){
            System.out.print(n+" is an even number.");
        }
        else{
            System.out.print(n+" is an odd number.");
        }
    }
    public boolean isEven(int n){
        return n%2==0;
    }
}

