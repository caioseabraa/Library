package library;

import java.util.*;


public class Main {
	
	static void menu (String a[]) {
		int c = 1;
		for (String v : a) {
			System.out.println(c+"-"+v);
			c++;
		}
	}
	
	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		String listChoices[] = {"Mostrar lista de Livros Cadastrados", "Adicionar Livro", "Remover Livro Cadastrado", "Sair"};
		boolean exit = true;
		System.out.println("BEM VINDO AO LIBRARY");
		System.out.println("---------------------");
		
		while(true) {
			menu(listChoices);
			System.out.print("Sua escolha: ");
			int cho = key.nextInt();
			
			if (cho < 1 || cho > listChoices.length) {
				System.out.print("Entrada inválida, Tente novamente!");
				continue;
			}
			
			else {
				switch (cho) {
				
					case 1:
						break;
					case 2:
						break;
					case 3:
						break;
					case 4:
						exit = false;
						break;
					default:
						System.out.print("Erro!");
						break;
				}
				if (exit == false) {
					break;
				}
			}
		}
		
	}

}
