import java.util.Scanner;
public class Car {
    String make;
    String model;
    int year;
    Car(String make,String model,int year){
        this.make=make;
        this.model=model;
        this.year=year;
    }
    void displayDetails(){
        System.out.println("Car Make: "+make);
        System.out.println("Car Model: "+model);
        System.out.println("Car Year: "+year);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter car make: ");
        String make=sc.nextLine();
        System.out.print("Enter car model: ");
        String model=sc.nextLine();
        System.out.print("Enter car year: ");
        int year=sc.nextInt();
        Car car=new Car(make,model,year);  
        car.displayDetails();
    }
}
