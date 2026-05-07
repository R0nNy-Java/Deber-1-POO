public class Pelotas {
    private String tipo;
    private String rebote;
    private  int tamaño;

    public Pelotas(){
        this.tipo="Sin definir";
        this.rebote="Sin definir";
        this.tamaño=0;
    }

    public Pelotas(String tipo){
        this.tipo=tipo;
    }

    public Pelotas(String tipo, int tamaño){
        this.tipo=tipo;
        this.tamaño=tamaño;
    }

    public Pelotas(String tipo,String rebote, int tamaño){
        this.tipo=tipo;
        this.rebote=rebote;
        this.tamaño=tamaño;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getRebote() {
        return rebote;
    }

    public void setRebote(String rebote) {
        this.rebote = rebote;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void setTamaño(int tamaño) {
        this.tamaño = tamaño;
    }

    public void estadistica(){
        System.out.println("Tipo de pelota: " + tipo + " | " + "Rebote: " + rebote + " | " + "Tamaño: " + tamaño);
    }

}
