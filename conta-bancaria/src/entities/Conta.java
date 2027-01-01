package entities;

public class Conta {
	//declarando atributos
	private String nome;
	private int numeroConta;
	private double saldoConta;
	//criando os contrutores

	public Conta(String nome, int numeroConta) {
		this.nome = nome;
		this.numeroConta = numeroConta;
	}
	
	public Conta(String nome, int numeroConta, double depositoInicial) {
		this.nome = nome;
		this.numeroConta = numeroConta;
		deposito(depositoInicial);
	}

	//implementando os métodos
	public void saque(double valorSacar) {
		saldoConta -= (valorSacar + 5.00);
	}
	public void deposito(double valorDepositar) {
		saldoConta += valorDepositar;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getNumeroConta() {
		return numeroConta;
	}
	public double getSaldoConta() {
		return saldoConta;
	}
	public String toString() {
		return "DADOS DA CONTA\n" + "\n"+"Nome: " + nome + ", Número da conta: " + numeroConta + ", Saldo da conta: $" + String.format("%.2f", saldoConta)+ "\n"  ;
	}

	
	
	
}
