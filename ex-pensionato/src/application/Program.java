package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Aluguel;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		//INICIANDO ARRAY
		Aluguel[] array = new Aluguel[10];
		//COLETANDO E VALIDANDO TAMANHO DO ARRAY
		System.out.print("Quantos estudantes vão alugar quartos? ");
		int n = sc.nextInt();
		while(n > 10 || n < 1) {
			System.out.println("CAPACIDADE NÃO PERMITIDA! CAPACIDADE SUPORTADA (1 A 10). ");
			System.out.print("Quantos estudantes vão alugar quartos? ");
			n = sc.nextInt();
		}
		
		//REGISTRO DE ALUGUEL DE QUARTOS
		for(int i = 0; i < n; i++) {
			System.out.printf("REGISTRO DO ESTUDANTE #%d%n", i+1);
			System.out.print("Nome: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Email: ");
			String email = sc.nextLine();
			System.out.print("Quarto desejado: ");
			int quarto = sc.nextInt();
			array[quarto] = new Aluguel(nome, email, quarto);
			System.out.println(" ");
		}
		System.out.println(" ");
		
		//RELATÓRIO DOS QUARTOS ORDENADOS
		System.out.println("QUARTOS OCUPADOS");
		for (int i = 0; i < array.length; i++) {
			if(array[i] != null) {
				System.out.println("Quarto " + array[i].getQuarto());
				System.out.println("Nome: " + array[i].getNome());
				System.out.println("Email: " + array[i].getEmail());
			}
		}
		
		sc.close();
	}

}
