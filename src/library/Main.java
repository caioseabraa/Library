package library;

import java.util.*;


public class Main {
	
	static void menu (String a[]) {
		int c = 1;
		for (String v : a) {
			System.out.println(c+"-"+v);
			c++;
		}}
		
	static void listBooks (String names[], String authors[], double prices[], int total) {
		System.out.println("ID-NOME-AUTOR-R$");
		for (int i = 0; i < total; i++) {
		
			System.out.println((i+1)+"-" +names[i]+"-"+authors[i]+"-"+prices[i]);
			
		}
	}
		
	
	
	
	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		String listChoices[] = {"Mostrar lista de Livros Cadastrados", "Adicionar Livro", "Remover Livro", "Sair"};
		boolean exit = false;
		
		String author[] = new String [100];
		double price[] = new double [100];
		String name[] = new String [100];
		int total = 0;
		
		System.out.println("BEM VINDO AO LIBRARY");
		System.out.println("---------------------");
		
		while(true) {
			menu(listChoices);
			System.out.print("Sua escolha: ");
			
			if (!key.hasNextInt()) {
			    System.out.println("Digite um número!");
			    key.next(); 
			    continue;
			}
			
			int cho = key.nextInt();
			
			if (cho < 1 || cho > listChoices.length) {
				System.out.println("Entrada inválida, Tente novamente!");
				System.out.printf("\n");
				continue;
			}
			
			else {
				switch (cho) {
				
					case 1:
						if (total == 0) {
							System.out.println("Não há livros cadastrados!");
							System.out.printf("\n");
							break;
						}
						else {
							listBooks(name,author,price,total);
							System.out.printf("\n");
						}
						break;
					case 2:
						if (total == name.length) {
							System.out.println("Limite Excedido");
							break;
						}
						key.nextLine();
						System.out.printf("Limite de Livros é: %d\n", 100-total);
						System.out.print("Digite o nome do livro: ");
						name[total] = key.nextLine();
						System.out.print("Digite o nome do autor: ");
						author[total] = key.nextLine();
						System.out.print("Digite o preço do livro: ");
						
						if (!key.hasNextDouble()) {
						    System.out.println("Digite um preço válido!");
						    key.next(); 
						    break;
						}
						
						price[total] = key.nextDouble();
						total++;
						System.out.println("Livro Cadastrado!");
						System.out.printf("\n");
						break;
					case 3:
						if (total == 0) {
							System.out.println("Não há livros cadastrados!");
							System.out.printf("\n");
							break;
						}
						
						listBooks(name,author,price,total);
						System.out.print("Digite o Id do livro a ser removido: ");
						if (!key.hasNextInt()) {
						    System.out.println("Digite um número!");
						    key.next(); 
						    break;
						}
						int esc = key.nextInt();
						if (esc > total || esc < 1) {
							System.out.println("Entrada Invalida!, tente novamente");
							System.out.printf("\n");
							break;
						}
						for (int i = esc - 1; i < total-1; i++) {
							name[i] = name[i+1];
							author[i] = author[i+1];
							price[i] = price[i+1];
						}
						total--;
						System.out.println("Livro removido com sucesso!");
						System.out.printf("\n");
						break;
					case 4:
						exit = true;
						break;
					default:
						System.out.println("Erro!");
						System.out.printf("\n");
						break;
				}
				System.out.printf("\n");
				if (exit == true) {
					break;
				}
			}
		}
		
	}

}
