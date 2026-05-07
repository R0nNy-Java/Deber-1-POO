public class Main {
    static void main() {
        SuperHeroe Superman = new SuperHeroe("Superman", "Super Fuerza", 9, 8);
        SuperHeroe Batman = new SuperHeroe("Batman", "Millonario");
        SuperHeroe Spiderman = new SuperHeroe();

        Superman.estadistica();
        Batman.setFuerza(5);
        Batman.setVelocidad(3);
        System.out.println("Heroe: " + Batman.getNombre() +"Super Poder: "+ Batman.getSuperPoder()+" Fuerza = " + Batman.getFuerza() + " Velocidad = " + Batman.getVelocidad());

        Spiderman.estadistica();


        Pelotas Pfutbol = new Pelotas("Futbol","Medio", 4);
        Pelotas Ppingpong = new Pelotas("PinPong", 2);
        Pelotas PBasket = new Pelotas();
        Pfutbol.estadistica();
        Ppingpong.setRebote("Alto");

        System.out.println("Pelota: " + Ppingpong.getTipo() + " | Rebote: " + Ppingpong.getRebote() + " | Tamaño: " + Ppingpong.getTamaño());

        TarjetasGraficas rtx4090 = new TarjetasGraficas("RTX", 40, 1600.00);
        TarjetasGraficas gtx1650 = new TarjetasGraficas("GTX", 16);
        TarjetasGraficas rxBasica = new TarjetasGraficas();

        rtx4090.estadistica();

        gtx1650.setPrecio(250.00);
        System.out.println("Grafica: " + gtx1650.getPrefijo() + " | Generacion: " + gtx1650.getGeneracion() + " | Precio: " + gtx1650.getPrecio());

        rxBasica.setPrefijo("RX");
        rxBasica.setGeneracion(500);
        rxBasica.setPrecio(150.00);
        rxBasica.estadistica();

        Musica musica1 = new Musica("Enemy", "Imagine Dragons", 2.53);
        Musica musica2 = new Musica("Believer", "Imagine Dragons");
        Musica musica3 = new Musica();

        musica1.estadistica();

        musica2.setDuracion(3.24);
        System.out.println("Musica: " + musica2.getTitulo() + " | Artista: " + musica2.getArtista() + " | Duracion: " + musica2.getDuracion());

        musica3.setTitulo("Natural");
        musica3.setArtista("Imagine Dragons");
        musica3.estadistica();

        Videojuegos juego = new Videojuegos("Super Mario Odyssey", "Nintendo Switch", 15);
        Videojuegos juego2 = new Videojuegos("Mario Kart 8", "Wii U");
        Videojuegos juego3 = new Videojuegos();

        juego.estadistica();

        juego2.setNiveles(48);
        System.out.println("Videojuego: " + juego2.getNombre() + " | Consola: " + juego2.getConsola() + " | Niveles: " + juego2.getNiveles());

        juego3.setNombre("Super Mario Bros");
        juego3.setConsola("NES");
        juego3.setNiveles(32);
        juego3.estadistica();





    }

}
