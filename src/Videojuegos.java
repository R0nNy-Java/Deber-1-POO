public class Videojuegos {
    private String nombre;
    private String consola;
    private int niveles;

    public Videojuegos(){
        this.nombre = "Sin definir";
        this.consola = "Sin definir";
        this.niveles = 0;
    }

    public Videojuegos(String nombre){
        this.nombre = nombre;
    }

    public Videojuegos(String nombre, String consola){
        this.nombre = nombre;
        this.consola = consola;
    }

    public Videojuegos(String nombre, String consola, int niveles){
        this.nombre = nombre;
        this.consola = consola;
        this.niveles = niveles;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getConsola() {
        return consola;
    }

    public void setConsola(String consola) {
        this.consola = consola;
    }

    public int getNiveles() {
        return niveles;
    }

    public void setNiveles(int niveles) {
        this.niveles = niveles;
    }

    public void estadistica(){
        System.out.println("Juego: " + nombre + " | Consola: " + consola + " | Niveles: " + niveles);
    }
}
