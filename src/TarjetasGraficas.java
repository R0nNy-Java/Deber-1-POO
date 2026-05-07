public class TarjetasGraficas {
    private String prefijo;
    private int generacion;
    private double precio;

    public TarjetasGraficas(){
        this.prefijo = "Sin definir";
        this.generacion = 0;
        this.precio = 0.0;
    }

    public TarjetasGraficas(String prefijo){
        this.prefijo = prefijo;
    }

    public TarjetasGraficas(String prefijo, int generacion){
        this.prefijo = prefijo;
        this.generacion = generacion;
    }

    public TarjetasGraficas(String prefijo, int generacion, double precio){
        this.prefijo = prefijo;
        this.generacion = generacion;
        this.precio = precio;
    }

    public String getPrefijo() {
        return prefijo;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    public int getGeneracion() {
        return generacion;
    }

    public void setGeneracion(int generacion) {
        this.generacion = generacion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void estadistica(){
        System.out.println("Prefijo: " + prefijo + " | Generacion: " + generacion + " | Precio: " + precio);
    }
}