import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void decoracion() {
        System.out.println("=====================================");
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
    public static Monstruo buscarMonstruo (ArrayList<Monstruo> monstruos,int id) {
//        Recorro la lista y uso el getter Id para compararlo con el ID que estoy buscando.
        for(int i = 0 ; i  < monstruos.size(); i++){
            if(monstruos.get(i).getId() == id){
                return monstruos.get(i);
            }
        }
        return null;
    }
    public static boolean registrarMonstruo(ArrayList<Monstruo> monstruos, Scanner sc) {
        int edad = -1;
        System.out.println("Ingresa el nombre del monstruo: ");
        String nombre = sc.nextLine();
        System.out.println("Ingresa la especie del monstruo: ");
        String especie = sc.nextLine();
            do{
                try {
                    System.out.println("Ingresa la edad del monstruo: ");
                    edad = Integer.parseInt(sc.nextLine());
                    if(edad < 0){
                        System.out.println("La edad no puede ser negativa");
                     }
                }catch(NumberFormatException e){
                    System.out.println("Error: La edad debe ser numerica");
                }
            }while(edad < 0);
        System.out.println("Ingresa el motivo del rechazo: ");
        String motivoRechazo = sc.nextLine();

            Monstruo nuevoMonstruo = new Monstruo(generarID(monstruos),nombre,especie,edad,motivoRechazo);
            monstruos.add(nuevoMonstruo);

        return true;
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
                    if(registrarMonstruo(monstruos, sc)){
                        System.out.println("Monstruo registrado exitosamente");
                    }else{
                        System.out.println("Error: Monstruo no registrado");
                    }
                    break;
                case 2:
                    decoracion();
                    System.out.println(" MOSTRANDO TODOS LOS MONSTRUOS ");
                    decoracion();
                    mostrarMonstruos(monstruos);
                    break;
                case 3:
                    boolean entradaCorrecta = false;
                    do{
                        System.out.println("Escribe el ID del monstruo: ");
                        String identificador = sc.nextLine();
                        try{
                            int id = Integer.parseInt(identificador);
                            entradaCorrecta = true;
                            Monstruo  resultado = buscarMonstruo(monstruos, id);
                            if(resultado != null){
                                System.out.println("Monstruo encontrado");
                                resultado.imprimir();
                            }else{
                                System.out.println("Monstruo no encontrado");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("Error: El Id Debe ser numérico");
                        }
                    }while(!entradaCorrecta);
                    break;
                case 4:
                    System.out.println("llamare a Modificar monstruo");
                    break;
                case 5:
                    adoptarMonstruo(monstruos, sc);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema");
                    break;
                default:
                    System.out.println("Opción no valida");
            }

        }while(opcion != 0);


    }
    private  static int generarID (ArrayList<Monstruo> monstruos) {
//      Buscaré el id máximo recorriendo la lista
        int idMaximo = 0;
        for(int i = 0; i < monstruos.size(); i++){
            if(monstruos.get(i).getId() > idMaximo){
                idMaximo = monstruos.get(i).getId();
            }
        }
//      Ahora le sumo uno para que el siguiente registro comience uno despues
        return idMaximo + 1;
    }
    public static void adoptarMonstruo(ArrayList<Monstruo> monstruos, Scanner sc) {
        int idMonstruo = - 1;
        do {
            System.out.println("Ingresa el ID del monstruo adoptado: ");
            String identificador = sc.nextLine();
            try {
                 idMonstruo = Integer.parseInt(identificador);
            } catch (NumberFormatException e) {
                System.out.println("Error: El ID debe ser numerica");
                idMonstruo = -1;
            }
        }while(idMonstruo == -1);

        Monstruo resultadoActual = buscarMonstruo(monstruos, idMonstruo);
        if(resultadoActual != null){
            monstruos.remove(resultadoActual);
            System.out.println("Monstruo adoptado exitosamente");
        }else{
            System.out.println("El monstruo no se encuentra registrado en el refugio");
        }
    }

    public static boolean guardar(ArrayList<Monstruo> monstruos) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try(BufferedWriter escritor = new BufferedWriter(new FileWriter("monstruos.json"))){
            gson.toJson(monstruos, escritor);
        }catch(IOException e){
            System.out.println("Error: Al escribir en el fichero");
            return false;
        }
        return true;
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
