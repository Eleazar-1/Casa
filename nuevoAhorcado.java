import java.util.ArrayList;
import java.util.Scanner;

public class nuevoAhorcado {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
       int opcion = menu(0);
       String palabra;
       ArrayList<String> cadena = new ArrayList<>();
       String oculta;
        switch (opcion) {
            case 1:
                System.out.println("Introduce una palabra");
                palabra=sc.nextLine();
                if (palabra.equals(null)) {
                    System.out.println("Palabra vacia");
                    break;
                }
                cadena.add(palabra);
                break;
            case 2:
                oculta = ocultarPalabra(palabra.get(0))

                break;
            case 3:
                
                break;
        
            default:
                System.out.println("Opcion no valida");
                break;
        }
    }
    static int menu(int o){
        System.out.println("----MENU---");
        System.out.println("1 Introducir palabra");
        System.out.println("2 Adivinar palabra");
        System.out.println("3 Salir");
        o = sc.nextInt();
        sc.nextLine();
        return o;
    }

    static String[] censurarPalabra(String[] p){
        p.replaceAll
    }
    

}
