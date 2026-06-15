import java.util.HashMap;
import java.util.Scanner;

class HashMapEg{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        HashMap<Integer,String> hm=new HashMap<>();
        System.out.print("Enter the number of Students: ");
        int t=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            System.out.print("Enter Student ID : ");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Student Name : ");
            String sname=sc.next();
            hm.put(id,sname);
        }
        System.out.println("Enter Student ID to search : ");
        int id=sc.nextInt();
        if(hm.containsKey(id)){
            System.out.println("Student Name : "+hm.get(id));
        }
        else{
            System.out.println("Student Not Found");
        }
        sc.close();
    }
}