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
			System.out.printf("Dados da %da pessoa:%n", i+1);
			System.out.print("Nome: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Idade: ");
			int idade = sc.nextInt();
			System.out.print("Altura: ");
			double altura = sc.nextDouble();
			Pessoa pessoa = new Pessoa(nome, idade, altura);
			array[i] = pessoa;
		}
		
		double somaAltura = 0;
		for (int i = 0; i < array.length; i++) {
			somaAltura += array[i].getAltura();
		}
		
		double alturaMedia = somaAltura / array.length;
		System.out.printf("Altura média: %.2f%n", alturaMedia);
		
		double contPorcentagemMenores = 0;
		String[] arrayNomesDeMenores = new String[n];
		for (int i = 0; i < array.length; i++) {
			if (array[i].getIdade() < 16) {
				arrayNomesDeMenores[i] = array[i].getNome();
				contPorcentagemMenores++;
			}
		}
		double porcentagemMenores = contPorcentagemMenores/array.length*100;
		System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", porcentagemMenores);
		for (int i = 0; i < array.length; i++) {
			if (arrayNomesDeMenores[i] != null) {
				System.out.println(arrayNomesDeMenores[i]);
			}
		}
		
		
		
		sc.close();
	}

}
