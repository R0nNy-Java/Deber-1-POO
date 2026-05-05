public class operadores {
    static void main() {

        int numero1 = 7;
        int numero2 = 5;
        int suma = 0;
        int resta = 0;
        suma = numero1 + numero2;
        System.out.println("suma = " + suma);
        resta = numero1 - numero2;
        System.out.println("resta = " + resta);
        int modulo ;
        modulo = numero1 % numero2;
        System.out.println("modulo = " + modulo);

        System.out.println("numero1 = " + numero1);
        numero1 = ++numero1;
        System.out.println("numero1 = " + numero1);
        numero1 = --numero1;
        System.out.println("numero1 = " + numero1);

        // 5 ejemplos para practicar operadores
        int stockInicial = 20;
        int vendidos = 8;
        int stockActual = stockInicial - vendidos;
        System.out.println("quedan en stock = " + stockActual);

        int cajasLibros = 15;
        int estantes = 4;
        int sobrante = cajasLibros % estantes;
        System.out.println("libros que no entraron en estantes = " + sobrante);

        int vidas = 0;
        vidas = ++vidas;
        vidas = ++vidas;
        System.out.println("numero de vidas = " + vidas);

        int totalMatriculas = 100;
        int matriculasCanceladas = 15;
        int matriculasFinal = totalMatriculas - matriculasCanceladas;
        System.out.println("total de matriculas final = " + matriculasFinal);

        int diasTotales = 30;
        int diasPasados = 12;
        int diasEntrega = diasTotales - diasPasados;
        System.out.println("dias que faltan para la entrega = " + diasEntrega);

        diasEntrega = --diasEntrega;
        System.out.println("paso un dia mas faltan para entrega = " + diasEntrega);
    }
}
