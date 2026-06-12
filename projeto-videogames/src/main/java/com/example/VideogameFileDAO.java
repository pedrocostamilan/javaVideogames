package com.example;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VideogameFileDAO {
    private String nomeArquivo = "videogames.csv";

    public VideogameFileDAO(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public List<Videogame> carregarVideogames() {
        List<Videogame> videogames = new ArrayList<>();
        int totalLinhas = 0;

        // Garante o uso de UTF-8 explicitamente na leitura
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(nomeArquivo), StandardCharsets.UTF_8))) {
            
            String linha;
            br.readLine(); // Pula o cabeçalho

            while ((linha = br.readLine()) != null) {
                totalLinhas++;
                String[] campos = linha.split(",");
                int qtdAtributos = campos.length;

                try {
                    Videogame game = null;

                    // Mapeia os dados dependendo da quantidade de colunas preenchidas
                    if (qtdAtributos == 1) {
                        int id = Integer.parseInt(campos[0].trim());
                        game = new Videogame(id);
                    } else if (qtdAtributos == 2) {
                        int id = Integer.parseInt(campos[0].trim());
                        String nome = campos[1].trim();
                        game = new Videogame(id, nome);
                    } else if (qtdAtributos == 3) {
                        int id = Integer.parseInt(campos[0].trim());
                        String nome = campos[1].trim();
                        String plataforma = campos[2].trim();
                        game = new Videogame(id, nome, plataforma);
                    } else if (qtdAtributos == 4) {
                        int id = Integer.parseInt(campos[0].trim());
                        String nome = campos[1].trim();
                        String plataforma = campos[2].trim();
                        // Parser robusto com tratamento de erro numérico
                        double preco = Double.parseDouble(campos[3].trim());
                        game = new Videogame(id, nome, plataforma, preco);
                    }

                    if (game != null) {
                        videogames.add(game);
                        System.out.println("[LOG] Linha " + totalLinhas + " mapeada com sucesso. Atributos detectados: " + qtdAtributos);
                    }

                } catch (NumberFormatException e) {
                    System.err.println("[ERRO] Linha " + totalLinhas + " com número mal formatado. Ignorada.");
                } catch (Exception e) {
                    System.err.println("[ERRO] Falha inesperada na linha " + totalLinhas + ": " + e.getMessage());
                }
            }
            System.out.println("\n--- Resumo da Importação ---");
            System.out.println("Total de registros processados com sucesso: " + videogames.size());
        } catch (IOException e) {
            System.err.println("[ERRO] Falha ao ler o arquivo CSV: " + e.getMessage());
        }
        return videogames;
    }
    
    public void gravarNoBanco(VideogameDAO dao) {
        List<Videogame> list = carregarVideogames();
        int inseridos = 0;
        for (Videogame v : list) {
            try {
                dao.inserir(v);
                inseridos++;
            } catch (SQLException e) {
                System.err.println("[ERRO] Não foi possível inserir o game: " + v.getNome());
            }
        }
        System.out.println("Sucesso: " + inseridos + " videogames gravados no Banco de Dados.");
    }
}