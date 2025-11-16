package contabancariaabstinterface;

public abstract class Conta implements Imprimivel{

	protected int numero;
	protected String titular;
	protected double saldo;
	
	
	Conta(int numero, String titular, double saldo){
		this.numero = numero;
		this.titular = titular;
		this.saldo = saldo;
	}
	
	public int getNumero() {
		return numero;
	}

	public String getTitular() {
		return titular;
	}
	
	public double getSaldo() {
		return saldo;
	}

	void depositar(double valor) throws ContaException{
		if(valor <= 0) {
			throw new ContaException("Valor inválido para depósito");
		}
		this.saldo += valor;
	}
	
	void exibirDados() {
		System.out.println("\n========================\n");
		System.out.println("Conta: " + numero + "\nTitular:" + titular + "\nSaldo: " + saldo);
	
	}
	
	public abstract boolean sacar(double valor);
	
	@Override
	public void imprimirExtrato() {
		exibirDados();
	}

}