package repository;

import models.Epi;
import config.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EpiRepository {

    public void adicionarEpi(Epi epi) {
        String sql = "INSERT INTO tb_epi (nm_epi, ca, validade_epi, quantidade) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, epi.getNm_epi());
            stmt.setInt(2, epi.getCa());
            stmt.setDate(3, new java.sql.Date(epi.getValidade_epi().getTime()));
            stmt.setInt(4, epi.getQuantidade());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                // Obter o ID gerado
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    epi.setId_epi(generatedKeys.getInt(1));
                }
                System.out.println("EPI adicionado com sucesso! ID: " + epi.getId_epi());
            }

        } catch (SQLException e) {
            System.out.println("Erro ao adicionar EPI: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Epi> obterTodosEpis() {
        List<Epi> epis = new ArrayList<>();
        String sql = "SELECT * FROM tb_epi ORDER BY nm_epi";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Epi epi = new Epi(
                    rs.getInt("id_epi"),
                    rs.getString("nm_epi"),
                    rs.getInt("ca"),
                    rs.getDate("validade_epi"),
                    rs.getInt("quantidade")
                );
                epis.add(epi);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao obter EPIs: " + e.getMessage());
            e.printStackTrace();
        }
        return epis;
    }

    public Epi obterEpiPorId(int id_epi) {
        String sql = "SELECT * FROM tb_epi WHERE id_epi=?";
        Epi epi = null;

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id_epi);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                epi = new Epi(
                    rs.getInt("id_epi"),
                    rs.getString("nm_epi"),
                    rs.getInt("ca"),
                    rs.getDate("validade_epi"),
                    rs.getInt("quantidade")
                );
            }
            rs.close();

        } catch (SQLException e) {
            System.out.println("Erro ao obter EPI por ID: " + e.getMessage());
            e.printStackTrace();
        }
        return epi;
    }

    public void atualizarEpi(Epi epi) {
        String sql = "UPDATE tb_epi SET nm_epi=?, ca=?, validade_epi=?, quantidade=? WHERE id_epi=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, epi.getNm_epi());
            stmt.setInt(2, epi.getCa());
            stmt.setDate(3, new java.sql.Date(epi.getValidade_epi().getTime()));
            stmt.setInt(4, epi.getQuantidade());
            stmt.setInt(5, epi.getId_epi());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("EPI atualizado com sucesso! ID: " + epi.getId_epi());
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar EPI: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void deletarEpi(int id_epi) {
        String sql = "DELETE FROM tb_epi WHERE id_epi=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id_epi);
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("EPI deletado com sucesso! ID: " + id_epi);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao deletar EPI: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Método adicional para atualizar apenas a quantidade
    public void atualizarQuantidade(int id_epi, int novaQuantidade) {
        String sql = "UPDATE tb_epi SET quantidade=? WHERE id_epi=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, novaQuantidade);
            stmt.setInt(2, id_epi);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Quantidade atualizada para " + novaQuantidade + " no EPI ID: " + id_epi);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar quantidade: " + e.getMessage());
            e.printStackTrace();
        }
    }
}