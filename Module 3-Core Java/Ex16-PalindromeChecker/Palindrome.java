import java.util.Scanner;
class Palindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
        String str=sc.nextLine();
        Palindrome p=new Palindrome();
        if(p.isPalindrome(str)){
            System.out.println(str+" is a palindrome.");
        }else{
            System.out.println(str+" is not a palindrome.");
        }
    }
    boolean isPalindrome(String str){
        String alpha=str.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        StringBuilder sb=new StringBuilder(alpha);
        return alpha.equals(sb.reverse().toString());
    }
}