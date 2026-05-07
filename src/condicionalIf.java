import java.util.Scanner;

public class condicionalIf {
    static void main() {

        // 5 ejercicios de if
        int nucleos;
        Scanner s = new Scanner(System.in);
        System.out.println("Ingrese el nuemro de Procesadores:");
        nucleos = s.nextInt();

        if (nucleos >= 16) {
            System.out.println(" es un prosesador de gama entusiasta ");
        } else if (nucleos >= 8) {
            System.out.println(" es un prosesador potente ");
        } else {
            System.out.println(" es un prosesador basico ");
        }


        int memoriaRam;
        System.out.println("\nIngrese cuanta Memoria RAM tiene su pc:");
        memoriaRam = s.nextInt();

        if (memoriaRam <= 4) {
            System.out.println(" insuficiente para programar ");
        } else if (memoriaRam <= 8) {
            System.out.println(" apenas para el intellij ");
        } else {
            System.out.println(" memoria ram exelente ");
        }


        int caramelos;
        System.out.println("\nIngrese la cantidad de Caramelos:");
        caramelos = s.nextInt();

        if (caramelos == 0) {
            System.out.println(" la bodega esta vasia nesesita abastesimiento ");
        } else if (caramelos < 20) {
            System.out.println(" quedan pocos dulces comprar mas ");
        } else {
            System.out.println(" stock de dulces completo ");
        }


        int vidas;
        boolean totem;
        System.out.println("\nCuantas vidas le quedan?:");
        vidas = s.nextInt();
        System.out.println("Tiene un totem de revivir? (true/false):");
        totem = s.nextBoolean();

        if (vidas > 0) {
            System.out.println(" puedes seguir jugando ");
        } else if (totem == true) {
            System.out.println(" usaste un item para revivir ");
        } else {
            System.out.println(" game over ");
        }


        double dineroCuenta;
        System.out.println("\nIngrese cuanto dinero tiene en la cuenta:");
        dineroCuenta = s.nextDouble();

        if (dineroCuenta <= 50) {
            System.out.println(" estas en crisis economica urgente ");
        } else if (dineroCuenta <= 200) {
            System.out.println(" tienes algo de dinero pero con cuidado ");
        } else {
            System.out.println(" tienes fondos suficientes en la cuenta ");
        }

    }
}
