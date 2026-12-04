import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void decoracion() {
        System.out.println("======================================");
    }
    public static void mostrarMonstruos(ArrayList<Monstruo> monstruos) {
        if (monstruos.isEmpty()) {
            System.out.println("La lista de Monstruos se encuentra vacía");
            return;
        }
        for (Monstruo m : monstruos) {
            m.imprimir();
        }
    }
    public static void menu(Scanner sc, ArrayList<Monstruo> monstruos) {

        String eleccion;
        int opcion;
        do {
            decoracion();
            System.out.println(" REFUGIO DE MONSTRUOS INCOMPRENDIDOS ");
            decoracion();
            System.out.println("1. Registrar nuevo monstruo");
            System.out.println("2. Mostrar todos los monstruos");
            System.out.println("3. Buscar monstruo por ID");
            System.out.println("4. Modificar monstruo");
            System.out.println("5. Adoptar monstruo");
            System.out.println("0. Salir");

            System.out.println("Selecciona una opción: ");
            try {
                eleccion = sc.nextLine();
                opcion = Integer.parseInt(eleccion);

            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número");
                opcion = -1;
//          Quiero evitar que se ejecute un doble mensaje de error porque asigno -1 a opción para evitar que se quede
//          con el valor anterior que introdujo el usuario por pantalla péro si no uso continue se ejecuta el default.
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("llamare a Registrar monstruo");
                    break;
                case 2:
                    decoracion();
                    System.out.println(" MOSTRANDO TODOS LOS MONSTRUOS ");
                    decoracion();
                    mostrarMonstruos(monstruos);
                    break;
                case 3:
                    System.out.println("llamare a Buscar monstruo");
                    break;
                case 4:
                    System.out.println("llamare a Modificar monstruo");
                    break;
                case 5:
                    System.out.println("llamare a Adoptar monstruo");
                    break;
                case 0:
                    System.out.println("Saliendo del sistema");
                    break;
                default:
                    System.out.println("Opción no valida");
            }

        }while(opcion != 0);


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Monstruo> monstruos = new ArrayList<>();
        Gson gson = new Gson();
        try(BufferedReader br = new BufferedReader(new FileReader("monstruos.json"))){
            Monstruo [] datos = gson.fromJson(br, Monstruo[].class);
            for (Monstruo m: datos){
                monstruos.add(m);
//          Prueba para ver como sale por pantalla después mejoro
//          la salida en la clase Mostruo y lo coloco en el menu no aquí.
//                m.imprimir();
            }
        }catch(IOException e){
            System.out.println("Error de lectura");
            return;
        }
        menu(sc,monstruos);


    }
}
