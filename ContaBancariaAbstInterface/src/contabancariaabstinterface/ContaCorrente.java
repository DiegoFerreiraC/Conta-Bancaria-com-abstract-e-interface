package contabancariaabstinterface;

public class ContaCorrente extends Conta {

	ContaCorrente(int numero, String titular, double saldo) {
		super(numero, titular, saldo);
	}

	@Override
	public boolean sacar(double valor) {

		double total = valor + 1;

		if (saldo >= total) {
			this.saldo -= total;
			System.out.println("Saque realizado com sucesso!");
			System.out.println("=== Extrato Conta Corrente === ");
			exibirDados();
			return true;
		} else {
			System.out.println("Não possui saldo suficiente para saque!");
			System.out.println("=== Extrato Conta Corrente === ");
			exibirDados();
			return false;
		}
	}

}