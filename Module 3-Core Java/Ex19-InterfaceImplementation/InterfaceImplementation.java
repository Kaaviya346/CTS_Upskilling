interface Playable{
    void play();
}
class Guitar implements Playable{
    @Override
    public void play(){
        System.out.println("Guitar sounds melodious");
    }
}
class Piano implements Playable{
    @Override
    public void play(){
        System.out.println("Piano produces soothing music");
    }
}
public class InterfaceImplementation{
    public static void main(String arg[]){
        Playable guitar=new Guitar();
        Playable piano=new Piano();
        guitar.play();
        piano.play();
        guitar.play();
    }
}