import java.util.*;
record Person(String name,int age){}

class Records{
    public static void main(String args[]){
        Person p1=new Person("Alice",30);
        Person p2=new Person("Bob",25);

        List<Person> p=Arrays.asList(
            p1,p2,
            new Person("Kaaviya",25),
            new Person("Leena",28),
            new Person("Mona",40),
            new Person("Pramila",22)
        );
        p.stream()
        .filter(person->person.age()>30)
        .forEach(System.out::println);
    }
}