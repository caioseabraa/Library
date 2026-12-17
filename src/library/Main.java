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
		menu(listChoices);
	}

}
