import java.sql.SQLOutput;

public class variablePrimitivas {
    static void main() {
        boolean estadoAlumno = true;
        boolean terceraMatricula;
        terceraMatricula = false;

        //5 Datos tipo Boolean

        boolean cuantaBancaria = true;
        boolean membresia = false;
        boolean permisos = true;
        boolean backup = false;
        boolean conexion = true;

        System.out.println("tercera Matricula => " + terceraMatricula);
        System.out.println("cuantaBancaria = " + cuantaBancaria);
        System.out.println("membresia = " + membresia);
        System.out.println("permisos = " + permisos);
        System.out.println("backup = " + backup);
        System.out.println("conexion = " + conexion);


        //5 datos tipo char


        char generoAlumno = 'M';
        char asistencia = 'A';
        char curso='B';
        char disco='D';
        char rango='C';
        char vocal='O';

        System.out.println("\ngeneroAlumno = " + generoAlumno);
        System.out.println("asistencia = " + asistencia);
        System.out.println("curso = " + curso);
        System.out.println("disco = " + disco);
        System.out.println("rango = " + rango);
        System.out.println("vocal = " + vocal);



        byte edadAlumno;
        edadAlumno = 18;
        //5 datos tipo byte

        byte mes = 12;
        byte dia = 30;
        byte calificacion = 10;
        byte turno = 40;
        byte grupoEstudio = 3;


        System.out.println("El alumno tiene = " + edadAlumno + " años ");
        System.out.println("mes = " + mes);
        System.out.println("dia = " + dia);
        System.out.println("calificacion = " + calificacion);
        System.out.println("turno = " + turno);
        System.out.println("grupoEstudio = " + grupoEstudio);



        short diaAnio = 360;
        //5 datos short
        short grados = 365;
        short temperaturaKelvin = 110;
        short salarioBasico = 420;
        short codigoNumerico = 593;
        short alturachimborazo = 6263;

        System.out.println("grados = " + grados);
        System.out.println("temperaturaKelvin = " + temperaturaKelvin);
        System.out.println("salarioBasico = " + salarioBasico);
        System.out.println("codigoNumerico = " + codigoNumerico);
        System.out.println("alturachimborazo = " + alturachimborazo);
        System.out.println("dia del año = " + diaAnio);

        float pi = 3.1416f;

        //5 datos tipo float
        float precioSuper = 3.92f;
        float precioExtra = 2.40f;
        float precioDiesel = 1.75f;
        float gravedad = 9.81f;
        float velocidadSonido = 343.2f;

        System.out.println("\nprecioSuper = " + precioSuper);
        System.out.println("precioExtra = " + precioExtra);
        System.out.println("precioDiesel = " + precioDiesel);
        System.out.println("gravedad = " + gravedad);
        System.out.println("velocidadSonido = " + velocidadSonido);

        System.out.println("pi = " + pi);



        double numeroDouble = 32.465E2;

        //5 datos tipo double
        double coordenadaX = -78.467838;
        double coordenadaY = -0.180653;
        double impuestoIva = 0.15;
        double valorBitcoin = 64250.55;
        double latenciaRed = 0.00045;

        System.out.println("\ncoordenadaX = " + coordenadaX);
        System.out.println("coordenadaY = " + coordenadaY);
        System.out.println("impuestoIva = " + impuestoIva);
        System.out.println("valorBitcoin = " + valorBitcoin);
        System.out.println("numeroDouble = " + numeroDouble);

    }
}
