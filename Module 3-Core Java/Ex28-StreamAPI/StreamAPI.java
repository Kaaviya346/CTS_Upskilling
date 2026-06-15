import java.util.ArrayList;
import java.util.List;
class StreamAPI{
    public static void main(String args[]){
       List<Integer> l=new ArrayList<>();
       for(int i=1;i<=10;i++){
           l.add(i);
        }
        l.stream()
        .filter(a->a%2==0)
        .forEach(System.out::println);
    }
}