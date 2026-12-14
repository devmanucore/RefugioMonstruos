public class Monstruo {
    private static int contador = 115;
    private int id;
    private String nombre;
    private String especie;
    private int edad;
    private String motivoRechazo;

    public Monstruo(String nombre, String especie, int edad, String motivoRechazo) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.motivoRechazo = motivoRechazo;
        contador++;
        this.id = contador;
    }

    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getEspecie() {
        return especie;
    }
    public int getEdad() {
        return edad;
    }
    public String getMotivoRechazo() {
        return motivoRechazo;
    }


    public void imprimir(){
        System.out.println("ID: " + id + " Nombre: " + nombre + " Especie: " +  especie + " Edad: " + edad + " MotivoRechazo: " + motivoRechazo);
    }
}
