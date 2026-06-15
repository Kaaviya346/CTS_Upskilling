import java.util.ArrayList;
import java.util.Scanner;
class ArrayListEg{
    public static void main(String arg[]){
        
        Scanner sc=new Scanner(System.in);
        ArrayList<String> list=new ArrayList<>();
        System.out.print("Enter number of elements: ");
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.print("Enter student name: ");
            String name=sc.nextLine();
            list.add(name);
        }
        System.out.println("\nStudent Names:");
        for(String name:list){
            System.out.println(name);
        }
        sc.close();
    }
}