package org.example;

import java.util.Random;
import java.util.Scanner;

public class Facejack {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();
        boolean opcion =false;


            System.out.println("*** Bienvenido al Fackejack ");
            int numerobienvenida = aleatorio.nextInt(17, 21) + 1;
            System.out.println("tu carta es " + numerobienvenida);
            int numeroaleatorio = aleatorio.nextInt(2, 11) + 1;
            System.out.println("tu puntuacion es: " + numeroaleatorio);

            System.out.println("--------------------");
        do {
            System.out.println("¿quieres lanzar otra carta(s/n)");
             opcion = sc.nextLine().equals("s");
             numeroaleatorio += numeroaleatorio;
             System.out.println("tu carte es "+numerobienvenida);
             System.out.println("puntuacion actual: "+numeroaleatorio);
            if (numeroaleatorio>numerobienvenida) {
                System.out.println("enhorabuena has ganado");
                break;
            }


        }while (opcion == true);

    }
}




