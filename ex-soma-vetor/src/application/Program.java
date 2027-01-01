package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantos números você vai digitar? ");
		int N = sc.nextInt();
		
		double[] array = new double[N];
		for(int i = 0; i < array.length; i++) {
			System.out.print("Digite um número: ");
			array[i] = sc.nextDouble();
		}
		
		System.out.println(" ");
		System.out.print("VALORES = ");
		for( int i = 0; i < array.length; i++) {
			System.out.print(array[i] +" ");
		}
		
		System.out.println(" ");
		double sum = 0;
		for (int i = 0; i < array.length; i++) {
			sum += array[i];
		}
		System.out.printf("SOMA = %.2f%n", sum);
		System.out.printf("MEDIA = %.2f%n", (sum/array.length));
		
		sc.close();
	}

}
