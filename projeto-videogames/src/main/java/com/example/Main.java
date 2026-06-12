package com.example;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            VideogameDAO dao = new VideogameDAO("jdbc:sqlite:videogames.db");
            VideogameFileDAO fileDAO = new VideogameFileDAO("videogames.csv");
        
            while (true) {
                System.out.println("\n===== MENU VIDEOGAMES =====");
                System.out.println("1. Cadastrar videogame manual");
                System.out.println("2. Listar videogames");
                System.out.println("3. Buscar por nome");
                System.out.println("4. Atualizar videogame");
                System.out.println("5. Deletar videogame");
                System.out.println("6. Importar do CSV");
                System.out.println("0. Sair");
                System.out.print("Escolha: ");
                
                int op = Integer.parseInt(scanner.nextLine());

                switch (op) {
                    case 1: {
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("Plataforma: ");
                        String plataforma = scanner.nextLine();
                        System.out.print("Preço: ");
                        double preco = Double.parseDouble(scanner.nextLine());
                        dao.inserir(new Videogame(nome, plataforma, preco));
                        System.out.println("Cadastrado com sucesso!");
                        break;
                    }
                    case 2: {
                        System.out.println("Ordenar por: [1] Nome ou [2] Preço?");
                        String ordem = scanner.nextLine().equals("2") ? "preco" : "nome";
                        List<Videogame> lista = dao.listar(ordem);
                        if(lista.isEmpty()) {
                            System.out.println("Nenhum videogame cadastrado.");
                        } else {
                            for (Videogame v : lista) {
                                System.out.printf("ID: %2d | %-25s | %-15s | R$ %6.2f%n", v.getId(), v.getNome(), v.getPlataforma(), v.getPreco());
                            }
                        }
                        break;
                    }
                    case 3: {
                        System.out.print("Nome a buscar: ");
                        String nomeBusca = scanner.nextLine();
                        Videogame v = dao.buscarPorNome(nomeBusca);
                        if (v != null)
                            System.out.printf("Encontrado: ID %d | %s | %s | R$ %.2f%n", v.getId(), v.getNome(), v.getPlataforma(), v.getPreco());
                        else
                            System.out.println("Não encontrado.");
                        break;
                    }
                    case 4: {
                        System.out.print("ID do videogame a atualizar: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Novo nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("Nova plataforma: ");
                        String plataforma = scanner.nextLine();
                        System.out.print("Novo preço: ");
                        double preco = Double.parseDouble(scanner.nextLine());
                        dao.atualizar(new Videogame(id, nome, plataforma, preco));
                        System.out.println("Atualizado com sucesso!");
                        break;
                    }
                    case 5: {
                        System.out.print("ID do videogame a deletar: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        dao.deletar(id);
                        System.out.println("Deletado com sucesso!");
                        break;
                    }
                    case 6: {
                        fileDAO.gravarNoBanco(dao);
                        break;
                    }
                    case 0: {
                        System.out.println("Saindo...");
                        return;
                    }
                    default: 
                        System.out.println("Opção inválida.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro de Banco de Dados: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro: Digite um número válido nos campos numéricos.");
        }
    }
}