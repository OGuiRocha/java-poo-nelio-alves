package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantos números você vai digitar? ");
		int n = sc.nextInt();
		int[] array = new int[n];
		
		for(int i = 0; i < array.length; i++) {
			System.out.print("Digite um número: ");
			array[i] = sc.nextInt();
		}
		System.out.println(" ");
		
		System.out.println("NÚMEROS PARES: ");
		
		int contPares = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {
				System.out.printf(" %d ", array[i]);
				contPares++;
			}
		}
		System.out.println(" ");
		
		System.out.println(" ");
		System.out.println("QUANTIDADE DE PARES = "+ contPares );
		
		sc.close();
	}

}
