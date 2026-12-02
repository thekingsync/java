package Ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		   Scanner teclado = new Scanner(System.in);

	        int numero;

	        System.out.print("Introduce un número: ");
	        numero = teclado.nextInt();

	        while (numero >= 0) {
	            System.out.println("El cuadrado es: " + (numero * numero));

	            System.out.print("Introduce otro número: ");
	            numero = teclado.nextInt();
	        }

	        System.out.println("Fin del programa.");
	     
	    }
	

	
}