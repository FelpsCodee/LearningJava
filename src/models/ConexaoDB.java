package models;

import java.sql.Connection;
import java.sql.DriverManager;


public class ConexaoDB {

    private static final String URL = "jdbc:postgresql://localhost:5432/meu_banco";
    private static final String USUARIO = "postgres"; // Geralmente 'postgres'
    private static final String SENHA = "123456";

    public Integer conectar() {
        Connection conexao = null;
        try {
            Class.forName("org.postgresql.Driver");

            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);

            System.out.println("Conexão estabelecida com sucesso!");

        } catch (Exception e) {
            System.err.println("Erro ao conectar com o banco de dados PostgreSQL!");
            e.printStackTrace();
        }
        return 1;
    }
}