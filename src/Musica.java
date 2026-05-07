public class Musica {
    private String titulo;
    private String artista;
    private double duracion;

    public Musica(){
        this.titulo = "Sin definir";
        this.artista = "Sin definir";
        this.duracion = 0.0;
    }

    public Musica(String titulo){
        this.titulo = titulo;
    }

    public Musica(String titulo, String artista){
        this.titulo = titulo;
        this.artista = artista;
    }

    public Musica(String titulo, String artista, double duracion){
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public void estadistica(){
        System.out.println("Titulo: " + titulo + " | Artista: " + artista + " | Duracion: " + duracion);
    }
}