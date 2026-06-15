import java.util.Scanner;

class StringReversal{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String:");
        String str=sc.nextLine();
        StringReversal sr=new StringReversal();
        System.out.println("Reversed String: "+sr.reverse(str));
    }
    String reverse(String str){
        StringBuilder rev = new StringBuilder(str).reverse();
        return rev.toString();
    }
}
