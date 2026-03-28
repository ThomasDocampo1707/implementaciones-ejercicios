import org.uade.structure.Implementation.Lista;
import org.uade.structure.definition.LinkedListADT;

public class    Main {
    public static void main(String[] args) {
        System.out.println("hola!");
        LinkedListADT ln= new Lista();
        System.out.println("el size es:" + ln.size());
        System.out.println("esta vacia:" + ln.isEmpty());
         ln.add(2);
        System.out.println("esta vacia:" + ln.isEmpty());
        System.out.println("el size es:" + ln.size());
         ln.add(2);
        System.out.println("el size es:" + ln.size());
         ln.add(2);
        ln.add(2);
        ln.add(2);
         System.out.println("el size es:" + ln.size());
    }}