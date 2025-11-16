package contabancariaabstinterface;

public class ContaPoupanca extends Conta {

	ContaPoupanca(int numero, String titular, double saldo) {
		super(numero, titular, saldo);
	}

	@Override
	public boolean sacar(double valor) {
		if (saldo >= valor) {
			this.saldo -= valor;
			System.out.println("Saque realizado com sucesso!");
			System.out.println("=== Extrato Conta Poupança === ");
			exibirDados();
			return true;
		} else {
			System.out.println("Não possui saldo suficiente para saque!");
			System.out.println("=== Extrato Conta Poupança === ");
			exibirDados();
			return false;
		}
	}

}
