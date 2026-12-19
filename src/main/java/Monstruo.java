public class Monstruo {
    private int id;
    private String nombre;
    private String especie;
    private int edad;
    private String motivoRechazo;

    public Monstruo(int id , String nombre, String especie, int edad, String motivoRechazo) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.motivoRechazo = motivoRechazo;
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

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setMotivoRechazo(String motivoRechazo) {
        this.motivoRechazo = motivoRechazo;
    }


    public void imprimir(){
        System.out.println("| " + "ID: "  + id + " |"+ " Nombre: " + nombre + " |" + " Especie: "
                          +  especie + " |" + " Edad: "  + edad + " |" + " MotivoRechazo: "
                          + motivoRechazo + " |");
        System.out.println();


    }
}
