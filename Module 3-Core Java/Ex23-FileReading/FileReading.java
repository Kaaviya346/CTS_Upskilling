import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class FileReading{
    public static void main(String arg[]){
        try{
            FileReader r=new FileReader("output.txt");
            BufferedReader br=new BufferedReader(r);
            String line;
            while((line=br.readLine())!=null){
                System.out.println(line);
            }
            br.close();
        }
        catch(IOException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}