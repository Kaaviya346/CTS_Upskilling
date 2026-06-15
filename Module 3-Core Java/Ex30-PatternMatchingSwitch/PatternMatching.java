class PatternMatching{
    public static void main(String arg[]){
        checkType("Hello");
        checkType(24);
        checkType(3.24);
        checkType(true);
        checkType(null);
    }
    static void checkType(Object obj){
        switch(obj){
            case String s-> System.out.println("It's a string: "+s);
            case Integer i-> System.out.println("It's an integer: "+i);
            case Double d-> System.out.println("It's a double: "+d);
            case Boolean b-> System.out.println("It's a boolean: "+b);
            case null-> System.out.println("It's null");
            default-> System.out.println("Unknown type");
        }
    }
}