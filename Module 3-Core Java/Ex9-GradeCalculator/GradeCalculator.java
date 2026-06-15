import java.util.Scanner;
class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the score: ");
        double score=sc.nextDouble();
        GradeCalculator gc=new GradeCalculator();
        char grade=gc.calculateGrade(score);
        System.out.println("Grade: " + grade);
    }
    public char calculateGrade(double score) {
        if (score>=90) {
            return 'A';
        } else if (score>=80) {
            return 'B';
        } else if (score>=70) {
            return 'C';
        } else if (score>=60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}