import java.io.FileWriter;
import java.io.IOException;
class FileWriting{
    public static void main(String arg[]){
        try{
            FileWriter w=new FileWriter("output.txt");
            w.write("Hello, this is Kaaviya from IT department");
            w.close();
            System.out.println("File written successfully.");
        }
        catch(IOException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}