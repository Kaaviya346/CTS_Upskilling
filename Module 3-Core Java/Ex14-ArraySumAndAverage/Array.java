import java.util.Scanner;
class Array{
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of elements:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Array ar=new Array();
        System.out.println("Sum of array elements: "+ar.sum(arr));
        System.out.println("Average of array elements: "+ar.avg(arr));
    }
    int sum(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }

    double avg(int arr[]){
        int sum=sum(arr);
        return (double)sum/arr.length;
    }
}