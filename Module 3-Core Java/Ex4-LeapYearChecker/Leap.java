import java.util.Scanner;
class Leap{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        Leap l=new Leap();
        System.out.println("Enter a year:");
        int year=sc.nextInt();
        if(l.isLeapYear(year)){
            System.out.println(year+" is a leap year.");
        }
        else{
            System.out.println(year+" is not a leap year.");
        }
    }
    public boolean isLeapYear(int year){
        if(year%4==0){
           if(year%100!=0){
            return true;
           }
           else if(year%400==0){
            return true;
           }
        }
        return false;
    }
}