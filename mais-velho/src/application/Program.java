package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Pessoa;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantas pessoas você vai digitar? ");
		int n = sc.nextInt();
		Pessoa[] array = new Pessoa[n];
		
		for(int i = 0; i < array.length; i++) {
			System.out.printf("Dados da %da pessoa: %n",i+1);
			System.out.print("Nome: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Idade: ");
			int idade = sc.nextInt();
			array[i] = new Pessoa(nome, idade);
		}
		
		int aux = 0;
		int auxPos = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].getIdade() > aux) {
				aux = array[i].getIdade();
				auxPos = i;
			}	
		}
		
		System.out.println("PESSOA MAIS VELHA: "+ array[auxPos].getNome());
		
		sc.close();
	}

}
