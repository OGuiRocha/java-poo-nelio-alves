package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Pessoa;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Quantas pessoas serão digitadas? ");
		int n = sc.nextInt();
		Pessoa[] array = new Pessoa[n];

		for (int i = 0; i < array.length; i++) {
			System.out.printf("Altura da %da pessoa: ", i + 1);
			double altura = sc.nextDouble();
			System.out.printf("Gênero da %da pessoa: ", i + 1);
			char sexo = sc.next().charAt(0);
			array[i] = new Pessoa(altura, sexo);
		}

		// ORDENAÇÃO DE ARRAY E COLETA DE MENOR E MAIOR ALTURA

		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i].getAltura() > array[j].getAltura()) {
					Pessoa aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}
		System.out.println("Menor altura = " + String.format("%.2f", array[0].getAltura()));
		System.out.println("Maior altura = " + String.format("%.2f", array[array.length - 1].getAltura()));

		// MÉDIA ALTURA DAS MULHERES
		double soma = 0;
		int contMulheres = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].getSexo() == 'F' || array[i].getSexo() == 'f') {
				soma += array[i].getAltura();
				contMulheres++;
			}
		}
		double media = soma / contMulheres;
		if (contMulheres == 0) {
			System.out.println("Média das alturas das mulheres = Não há mulheres cadastradas.");
		} else {
			System.out.println("Média das alturas das mulheres = " + String.format("%.2f", media));
		}

		// NÚMERO DE HOMENS
		int contHomens = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].getSexo() == 'M' || array[i].getSexo() == 'm') {
				contHomens++;
			}
		}
		System.out.println("Número de homens = " + contHomens);

		sc.close();
	}

}
