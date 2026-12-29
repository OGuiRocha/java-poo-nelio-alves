package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Conta;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Conta conta;
		//coleta de variáveis temporárias para instanciar um dos construtores
		System.out.print("Número da conta: ");
		int numeroConta = sc.nextInt();
		sc.nextLine();
		System.out.print("Nome do titular da conta: ");
		String nome = sc.nextLine();
		//consulta ao usuário sobre depósito inicial
		System.out.print("Deseja fazer depósito inicial?(y/n) ");
		char depInicial = sc.next().charAt(0);
		//decide qual construtor vai ser instanciado
		if (depInicial == 'y') {
			System.out.print("Digite o valor do depósito inicial: ");
			double depositoInicial = sc.nextDouble();
			conta = new Conta(nome, numeroConta, depositoInicial);
		}else {
			conta = new Conta(nome, numeroConta);
		}
		//Exibição de dados bancários
		System.out.println(" ");
		System.out.println(conta);
		//DEPOSITO
		System.out.print("Digite o valor do depósito: ");
		double valorDepositar = sc.nextDouble();
		conta.deposito(valorDepositar);
		//Exibição de dados bancários
		System.out.println(" ");
		System.out.println("UPDATE: "+ conta);
		//SAQUE
		System.out.print("Digite o valor do saque: ");
		double valorSacar = sc.nextDouble();
		conta.saque(valorSacar);
		//Exibição de dados bancários
		System.out.println(" ");
		System.out.println("UPDATE: "+ conta);
		sc.close();
	}
}
