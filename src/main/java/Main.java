import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void decoracion() {
        System.out.println("=====================================");
    }public static boolean validarEntrada (String nombre) {
//        Valido que la entrada del usuario sea la correcta.
        return nombre != null && nombre.matches("[A-Za-záéíóúÁÉÍÓÚñÑüÜ]+( [A-Za-záéíóúÁÉÍÓÚñÑüÜ]+)*");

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
        String nombre;
        do{
            System.out.println("Ingresa el nombre del monstruo: ");
            nombre = sc.nextLine().strip();
            if(!validarEntrada(nombre)){
                System.out.println("Error: Nombre invalido");
            }
        }while(!validarEntrada(nombre));
        String especie;
        do {
            System.out.println("Ingresa la especie del monstruo: ");
            especie = sc.nextLine().strip();
            if(!validarEntrada(especie)){
                System.out.println("Error: especie invalida");
            }
        }while(!validarEntrada(especie));
        do {
            try {
                System.out.println("Ingresa la edad del monstruo: ");
                edad = Integer.parseInt(sc.nextLine());
                if (edad < 0) {
                    System.out.println("La edad no puede ser negativa");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: La edad debe ser numerica");
            }
        } while (edad < 0);
        String motivoRechazo;
        do {
            System.out.println("Ingresa el motivo del rechazo: ");
            motivoRechazo = sc.nextLine().strip();
            if (motivoRechazo.isBlank()) {
                System.out.println("Error: Motivo de Rechazo invalido");
            }

        }while (motivoRechazo.isBlank());

        Monstruo nuevoMonstruo = new Monstruo(generarID(monstruos), nombre, especie, edad, motivoRechazo);
        monstruos.add(nuevoMonstruo);
        guardar(monstruos);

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
                    if(modificarMonstruos(sc,monstruos)){
                        System.out.println("Monstruo Modificado exitosamente");
                    }
                    break;
                case 5:
                    adoptarMonstruo(monstruos, sc);
                    break;
                case 0:
                    if(guardar(monstruos)){
                        System.out.println("Guardado exitosamente");
                    }else{
                        System.out.println("Error: Fichero no guardado");
                    }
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
        }while(idMonstruo <= 0);

        Monstruo resultadoActual = buscarMonstruo(monstruos, idMonstruo);
        if(resultadoActual != null){
            monstruos.remove(resultadoActual);
            guardar(monstruos);
            System.out.println("Monstruo adoptado exitosamente");
        }else{
            System.out.println("El monstruo no se encuentra registrado en el refugio");
        }
    }
    public static boolean modificarMonstruos(Scanner sc, ArrayList<Monstruo> monstruos) {
        String idMonstruo = "";
        int id = -1;
        do {
            try {
                System.out.println("Ingresa el ID del monstruo: ");
                idMonstruo = sc.nextLine();
                id = Integer.parseInt(idMonstruo);
                if(id <= 0){
                    System.out.println("Error: El ID debe ser mayor que cero");
                }
            }catch(NumberFormatException e){
                System.out.println("Error: El ID debe ser numérico");
            }
        }while(id <= 0);

//      Guardo la referencia al monstruo encontrado o null si no existe.
        Monstruo resultadoMonstruo = buscarMonstruo(monstruos,id);
//      Si no encuentro al monstruo, devuelvo false y termino el método.
        if(resultadoMonstruo == null){
            System.out.println("Monstruo no encontrado");
            return false;
        }

        menuModificarMonstruos();


        String opcion = "";
        int eleccion = -1;

        do {
            try {
                System.out.print("Elige una opción:");
                opcion = sc.nextLine();
                eleccion = Integer.parseInt(opcion);
            }catch(NumberFormatException e){
                System.out.println("Error: debes escribir un número entre 1 y 5");
            }
        }while(eleccion <= 0 || eleccion > 5);

        switch (eleccion) {
            case 1:
                String nuevoNombre;
//              Reutilizo el método validarEntrada para asegurarme que el nombre nuevo sea válido.
                do {
                    System.out.println("Escribe el nombre del monstruo: ");
                    nuevoNombre = sc.nextLine().strip();
                    if(validarEntrada(nuevoNombre)){
                        resultadoMonstruo.setNombre(nuevoNombre);
                        guardar(monstruos);
                    }else{
                        System.out.println("Error: El nombre del monstruo no es valido");
                    }
                }while(!validarEntrada(nuevoNombre));
                break;
            case 2:
                String resultadoEdad = "";
                int nuevaEdad = -1;
                do {
                    try {
                        System.out.println("Escribe la edad del monstruo: ");
                        resultadoEdad = sc.nextLine();
                        nuevaEdad = Integer.parseInt(resultadoEdad);
                        if (nuevaEdad < 0) {
                            System.out.println("Error: La edad debe ser positiva");
                        }
                    }catch(NumberFormatException e){
                        System.out.println("Error: La edad debe ser numerica");
                    }
                }while(nuevaEdad < 0);
                resultadoMonstruo.setEdad(nuevaEdad);
                guardar(monstruos);
                break;
            case 3:
                String nuevaEspecie;
                do {
                    System.out.println("Escribe la especie del monstruo: ");
                    nuevaEspecie = sc.nextLine().strip();
                    if(validarEntrada(nuevaEspecie)){
                        resultadoMonstruo.setEspecie(nuevaEspecie);
                        guardar(monstruos);
                    }else{
                        System.out.println("Error: La especie no es valida");
                    }
                }while(!validarEntrada(nuevaEspecie));
                break;
            case 4:
                String rechazo;
                do {
                    System.out.println("Escribe el motivo de rechazo: ");
                    rechazo = sc.nextLine().strip();
                    if(!rechazo.isBlank()){
                        resultadoMonstruo.setMotivoRechazo(rechazo);
                        guardar(monstruos);
                    }else{
                        System.out.println("Error: El motivo de rechazo no es valido");
                    }
                }while(rechazo.isBlank());
                break;
            case 5:
                System.out.println("Volviendo al menu principal");
                return false;
            default:
                System.out.println("Opción no valida");

        }

        return true;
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
    public static void menuModificarMonstruos() {
        decoracion();
        System.out.println("1- Cambiar nombre del monstruo");
        System.out.println("2- Cambiar edad del monstruo");
        System.out.println("3- Cambiar especie del monstruo");
        System.out.println("4- Cambiar motivo de rechazo del monstruo");
        System.out.println("5- Salir");
        decoracion();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Monstruo> monstruos = new ArrayList<>();
        Gson gson = new Gson();
        try(BufferedReader br = new BufferedReader(new FileReader("monstruos.json"))){
            Monstruo [] datos = gson.fromJson(br, Monstruo[].class);
            for (Monstruo m: datos){
                monstruos.add(m);
            }
        }catch(IOException e){
            System.out.println("Error: Al leer el fichero");
            sc.close();
            return;
        }
        menu(sc,monstruos);
        sc.close();


    }
}
