public class variablesString {
    static void main() {
        String nombreAlumno = "Diego";
        String apellidoAlumno = "Roman";
        String direccion = "Velasco";
        String pais = "Ecuador";
        String librofav = "La Culpa de la vaca";
        String comidafav = "Ceviche";
        String colorfav = "Azul";


        System.out.println("Alumno: " + nombreAlumno + " " + apellidoAlumno + " | Direccion: " + direccion + " | Pais: " + pais + " | Libro Favorito: " + librofav + " | Comida: " + comidafav + " | Color: " + colorfav);

        String alumno = new String("texto de prueba       ");
        System.out.println("alumno =   " + alumno);

        //5 ejemplos de String instanciados
        String soda1 = new String("Guitig");
        String soda2 = new String("Fioravanti");
        String soda3 = new String("Tropical");
        String soda4 = new String("Manzana");
        String soda5 = new String("Inca Kola");

        System.out.println("soda1 = " + soda1);
        System.out.println("soda2 = " + soda2);
        System.out.println("soda3 = " + soda3);
        System.out.println("soda4 = " + soda4);
        System.out.println("soda5 = " + soda5);

        String alumno1 = "juan";
        String alumno2 = "Juan";

        System.out.println("los alumnos son iguales " +(alumno1 == alumno2));
        System.out.println("los alumnos son iguales = " + (alumno1.equalsIgnoreCase(alumno2)));

        System.out.println("alumno tiene " + alumno.length());
        System.out.println("alumno  " + alumno.trim());
        System.out.println("alumno2.toUpperCase() = " + alumno2.toUpperCase());
        System.out.println("alumno2 = " + alumno2.toLowerCase());


        // 5 ejemplos con metodos
        String dia1 = "lunes";
        String dia2 = "Lunes";
        String diaConEspacios = "   viernes   ";

        System.out.println("los dias son identicos " + (dia1 == dia2));
        System.out.println("es el mismo dia = " + (dia1.equalsIgnoreCase(dia2)));

        String dia3 = "miercoles";
        System.out.println("el dia miercoles tiene " + dia3.length() + " letras");

        System.out.println("dia sin espasios: " + diaConEspacios.trim());

        String dia4 = "Sabado";
        System.out.println("dia en mayusculas = " + dia4.toUpperCase());
        System.out.println("dia en minusculas = " + dia4.toLowerCase());
    }
}