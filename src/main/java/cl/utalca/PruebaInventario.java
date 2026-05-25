package cl.utalca;

import java.util.Scanner;

public class PruebaInventario {
    public static void main(String[] args) {
        InventarioLetras inv = new InventarioLetras("Hola Mundo");
        System.out.println("size: " + inv.size());
        System.out.println("isEmpty: " + inv.isEmpty());
        System.out.println("get('o'): " + inv.get('o'));
        System.out.println(inv);

        System.out.println(inv.encriptarCesar('a'));
        System.out.println(inv.encriptarPalabra("play", 3));

        /* // ______________________________________________________________
        // BLOQUE DE PRUEBA
        // __________________________________________________________________

        Scanner teclado = new Scanner(System.in);
        System.out.println("\n__Pruebas con Scanner__");
        System.out.print("Escribe algo para el inventario: ");
        String entrada = teclado.nextLine();

        InventarioLetras invPersonal = new InventarioLetras(entrada);
        System.out.println("El resultado del inventario: " + invPersonal);
        System.out.println("La cantidad de letras: " + invPersonal.size());

        System.out.print("Escribe una palabra para ser cifrada en cesar: ");
        String palabraCifrar = teclado.next();
        System.out.println("La palabra cifrada: " + invPersonal.encriptarPalabra(palabraCifrar, 3));
        teclado.close();
        // ___________________________________________________________________
        */
    }
}