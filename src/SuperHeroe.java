public class SuperHeroe {
    private String nombre;
    private  String superPoder;
    private int fuerza;
    private int velocidad;

public SuperHeroe(){
        this.nombre="Sin nombre";
        this.superPoder="Sin poder";
        this.fuerza=0;
        this.velocidad=3;
}
public SuperHeroe(String nombre){
    this.nombre=nombre;
}
public SuperHeroe(String nombre,String superPoder){
    this.nombre=nombre;
    this.superPoder=superPoder;
    }
public SuperHeroe (String nombre,String superPoder, int fuerza, int velocidad){
    this.nombre=nombre;
    this.superPoder=superPoder;
    this.fuerza=fuerza;
    this.velocidad=velocidad;
}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSuperPoder() {
        return superPoder;
    }

    public void setSuperPoder(String superPoder) {
        this.superPoder = superPoder;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public void estadistica(){
        System.out.println("Nombre de Heroe: " +nombre +"|" +"Super Poder:" +superPoder +"|" +"Fuerza:" +"|" +"Velocidad:" +velocidad);
    }
}
