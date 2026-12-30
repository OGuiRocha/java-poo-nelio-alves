package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.print("Quantos números você vai digitar? ");
		int N = sc.nextInt();
		while( N > 10) {
			System.out.print("Número máximo : 10, tente de novo, quantos números você vai digitar? ");
			N = sc.nextInt();
		}
		int[] array = new int[N];
		int[] arrayNeg = new int[N];
		for(int i = 0; i < array.length; i++) {
			System.out.print("Digite um número: ");
			array[i] = sc.nextInt();
			if(array[i] < 0) {
				arrayNeg[i] = array[i];
			}
		}
		System.out.println("NÚMEROS NEGATIVOS: ");
		for(int i = 0; i < arrayNeg.length; i++) {
			if(arrayNeg[i] < 0) {
				System.out.println(arrayNeg[i]);
			}
		}
		
		
		sc.close();
	}

}
