import java.util.Scanner;

public class condicionalSwitch {
    static void main() {
        int numeroDia;
        Scanner s = new Scanner(System.in);
        System.out.println("Ingrese el numero del dia 1 - 7 ");
        numeroDia =  s.nextInt();
        switch(numeroDia){
            case 1:
                System.out.println("lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("numero de dia invalido !");
        }



        int numero;
        System.out.println("Adivina el numero del 1 al 5 :");
        numero = s.nextInt();

        switch(numero){
            case 1:
                System.out.println(" incorrecto muy bajo ");
                break;
            case 2:
                System.out.println(" casi pero no ");
                break;
            case 3:
                System.out.println(" felicidades ganaste el premio mayor ");
                break;
            case 4:
                System.out.println(" te pasaste por poco ");
                break;
            case 5:
                System.out.println(" perdiste sigue participando ");
                break;
            default:
                System.out.println(" numero fuera de rango ");
        }


        int pais;
        System.out.println("\nCual es el pais mas grande del mundo? (1: China, 2: Rusia, 3: Canada):");
        pais = s.nextInt();

        switch(pais){
            case 1:
                System.out.println(" incorrecto aunque tiene mucha gente ");
                break;
            case 2:
                System.out.println(" correcto es el pais con mas territorio ");
                break;
            case 3:
                System.out.println(" incorrecto es el segundo mas grande ");
                break;
            default:
                System.out.println(" esa opcion no vale ");
        }


        int rio;
        System.out.println("\nCual es el rio mas largo del mundo? (1: Amazonas, 2: Nilo, 3: Misissipi):");
        rio = s.nextInt();

        switch(rio){
            case 1:
                System.out.println(" correcto el amazonas es el mas largo ");
                break;
            case 2:
                System.out.println(" incorrecto antes se creia que era este ");
                break;
            case 3:
                System.out.println(" incorrecto ese esta en norteamerica ");
                break;
            default:
                System.out.println(" numero de rio invalido ");
        }


        int montaña;
        System.out.println("\nCual es la montaña mas alta del mundo? (1: K2, 2: Everest, 3: Chimborazo):");
        montaña = s.nextInt();

        switch(montaña){
            case 1:
                System.out.println(" incorrecto es la segunda mas alta ");
                break;
            case 2:
                System.out.println(" correcto el everest es la mas alta del planeta ");
                break;
            case 3:
                System.out.println(" incorrecto es el punto mas cercano al sol pero no la mas alta ");
                break;
            default:
                System.out.println(" opcion de montaña no valida ");
        }


        int pequeño;
        System.out.println("\nCual es el pais mas pequeño del mundo? (1: Monaco, 2: El Vaticano, 3: Malta):");
        pequeño = s.nextInt();

        switch(pequeño){
            case 1:
                System.out.println(" incorrecto es muy chico pero no el mas pequeño ");
                break;
            case 2:
                System.out.println(" exelente el vaticano es el mas pequeño de todos ");
                break;
            case 3:
                System.out.println(" incorrecto este es una isla mas grande ");
                break;
            default:
                System.out.println(" error al elegir el pais ");
        }
    }


}
