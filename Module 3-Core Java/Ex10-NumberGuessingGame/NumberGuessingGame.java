import java.util.Scanner;
class NumberGuessingGame{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        int num=(int)(Math.random()*100)+1;
        int guess=0;
        while(guess!=num){
            System.out.print("Guess the number (between 1 and 100): ");
            guess=sc.nextInt();
            if(guess<num){
                System.out.println("Too low! Try again.");
            } else if(guess>num){
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Congratulations! You guessed the number.");
            }
        }
    }
}