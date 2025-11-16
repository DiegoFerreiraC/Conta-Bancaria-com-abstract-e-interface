package contabancariaabstinterface;

import java.util.Random;
import java.util.Scanner;

public class Banco {
	public static void main(String[] args)  {
		
		Conta[] contas = new Conta[10];
		int indice = 0;
		
		Scanner sc = new Scanner(System.in);
		
		int escolha = 9999;
		
		while(escolha != 0) {
			
			System.out.println(
			        "\n=== MENU BANCO ===\n" +
			        "1 - Criar Conta Corrente\n" +
			        "2 - Criar Conta Poupança\n" +
			        "3 - Depositar\n" +
			        "4 - Sacar\n" +
			        "5 - Listar contas\n" +
			        "6 - Imprimir extrato de uma conta\n" +
			        "0 - Sair");
			escolha = sc.nextInt();
			
			try {
			if(escolha == 1) {
				if(indice < contas.length ) {
				int numerogerado = new Random().nextInt(90) + 100;
				
				sc.nextLine();
				
				System.out.println("Digite seu nome: ");
				String nome = sc.nextLine();
				
				contas[indice] = new ContaCorrente(numerogerado, nome, 0.0);
				indice++;
				
				System.out.println("Conta criada com sucesso! \nNúmero: " + numerogerado);

			}else {
				System.out.println("Banco lotado!!!!");
			}
			}
			
			if(escolha == 2) {
				
				if(indice < contas.length ) {
				int numerogerado = new Random().nextInt(90) + 100;
				
				sc.nextLine();
				
				System.out.println("Digite seu nome: ");
				String nome = sc.nextLine();
					
				contas[indice] = new ContaPoupanca(numerogerado, nome, 0.0);
				indice++;
				
				System.out.println("Conta criada com sucesso! \nNúmero: " + numerogerado);

				}
				else {
					System.out.println("Banco lotado!!!!");
				}	
			}

			if(escolha == 3) {
				
				System.out.println("Digite o número da conta que deseja depositar:");
				int contaNum = sc.nextInt();
				
				
				System.out.println("Digite o valor que deseja depositar:");
				double deposito = sc.nextDouble();
				
				boolean encontrou = false;
				
				for (Conta conta : contas) {	
					
				    if (conta != null && conta.getNumero() == contaNum) {
				    	conta.depositar(deposito);
				    	conta.imprimirExtrato();
				    	System.out.println("Depósito realizado com sucesso!");
				     	encontrou =true;
				    }
				    
				    
				}if (!encontrou) {
			    	System.out.println("Conta não encontrada!");
			    }

			}	
			if(escolha == 4) {
				
				System.out.println("Digite o número da conta que deseja sacar:");
				int contaNum = sc.nextInt();
				
				System.out.println("Digite o valor que deseja sacar:");
				double saque = sc.nextDouble();
				
				boolean encontrou = false;
				
				for (Conta conta : contas) {
							
				    if (conta != null && conta.getNumero() == contaNum) {
				    	conta.sacar(saque);
				    	encontrou =true;
				    }
				    
				    }if (!encontrou) {
			    	System.out.println("Conta não encontrada!");
			    }

			}
			if (escolha == 5) {
				
			    boolean encontrou = false;
			    
			    for (Conta conta : contas) {
			    	
			        if (conta != null) {
			            conta.exibirDados();
			            encontrou = true;
			        }
			    }
			    if (!encontrou) {
			        System.out.println("Não há contas cadastradas!");
			    }
			}
			
			if(escolha == 6) {
				
				System.out.println("Digite o número da conta que deseja imprimir extrato:");
				int contaNum = sc.nextInt();
				
				boolean encontrou = false;
				
				for (Conta conta : contas) {
				    if (conta != null && conta.getNumero() == contaNum) {
				    	conta.imprimirExtrato();
				    	encontrou = true;
				    }
				}
				if(!encontrou) {
					System.out.println("Conta não encontrada!");
				}

			}
			if(escolha == 0) {
				System.out.println("Saindo....");
			}
			
			}catch(Exception e){
				System.out.println("Erro: " + e.getMessage());
			}
		}
	}
}