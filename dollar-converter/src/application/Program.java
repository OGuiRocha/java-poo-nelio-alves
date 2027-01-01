package application;

import java.util.Locale;
import java.util.Scanner;

import entities.CurrencyConverter;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		//LER A COTAÇÃO DO DÓLAR
		System.out.println("What is the dollar price? ");
		CurrencyConverter.dollarPrice = sc.nextDouble();
		//LER O VALOR EM DÓLARES A SEER COMPRADO EM REAIS
		System.out.println("How many dollars you want buy? ");
		CurrencyConverter.dollarBeBought = sc.nextDouble();
		//INFORMAR O VALOR A SER PAGO EM REAIS (CONTANDO O IOF)
		System.out.println("The value to be paid in reais: "+ String.format("%.2f", CurrencyConverter.dollarToRealConverter()));
		
		sc.close();
	}

}
