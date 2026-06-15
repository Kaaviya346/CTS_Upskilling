import java.util.*;
class LambdaExpression{
    public static void main(String arg[]){
        List<String> l=new ArrayList<>();
        l.add("Java");
        l.add("Python");
        l.add("C++");
        l.add("JavaScript");
        l.add("Ruby");
        Collections.sort(l,(a,b)->a.compareTo(b));
        for(String s:l){
            System.out.println(s);
        }
    }
}