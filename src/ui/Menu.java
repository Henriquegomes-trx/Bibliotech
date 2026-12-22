package ui;
import model.Livro;
import repository.LivroRepository;
import service.LivroService;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private LivroService livroService = new LivroService();

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("========= Menu =========");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar Livros");
            System.out.println("3 - Buscar livro por código");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção.");

            while (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.next();
                System.out.println("Escolha uma opção.");
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1:
                    try {
                        System.out.println("Código: ");
                        int codigo = Integer.parseInt(scanner.nextLine());
                        System.out.println("Título: ");
                        String titulo = scanner.nextLine();
                        System.out.println("Autor: ");
                        String autor = scanner.nextLine();
                        System.out.println("Ano: ");
                        int ano = Integer.parseInt(scanner.nextLine());
                        Livro livro = new Livro(codigo, titulo, autor, ano);
                        livroService.cadastrar(livro);
                        System.out.println("Livro cadastrado com sucesso!");
                    } catch (NumberFormatException e) {
                        System.out.println("Digite apenas numeros inteiros para código e ano!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro ao cadastrar: " + e.getMessage());
                    }
                    break;

                case 2:
                    List<Livro> livros = livroService.listar();
                    System.out.println("=== Livros cadastrados no acervo ===");
                    if(livros.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado!");
                    } else {
                        for(Livro lv : livros) {
                            System.out.println(lv);
                        }
                    }
                    break;

                case 3:
                    try{
                        System.out.println("Digite o código: ");
                        int codigo = Integer.parseInt(scanner.nextLine().trim());

                        Livro livro = livroService.buscarPorCodigo(codigo);
                        if(livro == null) {
                            System.out.println("Livro não encontrado!");
                        } else {
                            System.out.println(livro);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Digite apenas numeros inteiros para o código!");
                    } break;

                case 0:
                    System.out.println("Saindo ...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }   break;

        } while (opcao != 0 );


    }



}
