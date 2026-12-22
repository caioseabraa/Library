# Library

Sistema de biblioteca em Java, executado no terminal. Projeto de estudo para praticar lógica, arrays, métodos e entrada de dados com `Scanner`.

## Funcionalidades

- Listar os livros cadastrados
- Adicionar um livro (nome, autor e preço)
- Remover um livro pelo número da lista
- Validação das entradas: opções do menu, IDs e preço

## Como funciona

Os livros ficam guardados em três arrays paralelos (`name`, `author` e `price`) com limite de **100 livros**. A variável `total` guarda quantos livros estão cadastrados de verdade. Ao remover um livro, os seguintes são puxados uma posição para trás e o `total` diminui.

## Como executar

Requisitos: JDK 21 ou superior.

```bash
cd src
javac library/Main.java
java library.Main
```

Também dá para abrir o projeto no Eclipse e executar a classe `library.Main`.

## Exemplo de uso

```
BEM VINDO AO LIBRARY
---------------------
1-Mostrar lista de Livros Cadastrados
2-Adicionar Livro
3-Remover Livro
4-Sair
Sua escolha: 2
Limite de Livros é: 100
Digite o nome do livro: Dom Casmurro
Digite o nome do autor: Machado de Assis
Digite o preço do livro: 39,90
Livro Cadastrado!
```

O preço usa o formato decimal do idioma do sistema: vírgula (`39,90`) em português e ponto (`39.90`) em inglês.

## Estrutura

```
src/
  library/
    Main.java      menu, listagem, cadastro e remoção
```

## Próximos passos

- [ ] Interface do terminal mais organizada
- [ ] Salvar os livros em arquivo
- [ ] Buscar livro por nome ou autor
- [ ] Trocar os arrays paralelos por uma classe `Book` com `ArrayList`
