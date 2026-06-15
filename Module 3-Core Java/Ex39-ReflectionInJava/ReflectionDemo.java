import java.lang.reflect.*;

public class ReflectionDemo {

    public static void main(String[] args) throws Exception {

        // 1. Load class dynamically
        Class<?> cls = Class.forName("Student");

        System.out.println("Class Name: " + cls.getName());

        // 2. Get all methods
        Method[] methods = cls.getDeclaredMethods();

        System.out.println("\nMethods in class:");

        for (Method m : methods) {
            System.out.println("Method: " + m.getName());

            // 3. Print parameters
            Class<?>[] params = m.getParameterTypes();
            System.out.print("Parameters: ");

            if (params.length == 0) {
                System.out.println("None");
            } else {
                for (Class<?> p : params) {
                    System.out.print(p.getSimpleName() + " ");
                }
                System.out.println();
            }
        }

        // 4. Create object dynamically
        Object obj = cls.getDeclaredConstructor().newInstance();

        System.out.println("\nInvoking methods dynamically:");

        // invoke show()
        Method showMethod = cls.getMethod("show");
        showMethod.invoke(obj);

        // invoke greet(String)
        Method greetMethod = cls.getMethod("greet", String.class);
        greetMethod.invoke(obj, "Kaaviya");
    }
}