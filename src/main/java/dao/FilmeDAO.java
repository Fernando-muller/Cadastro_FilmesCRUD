package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Filme;
import util.Conexao;

public class FilmeDAO {

    // INSERT
    public void inserir(Filme f) {
        String sql = "INSERT INTO filmes (titulo, categoria) VALUES (?, ?)";

        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, f.getTitulo());
            ps.setString(2, f.getCategoria());

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir filme\n" + e.getMessage());
        }
    }

    // UPDATE
    public void atualizar(Filme f) {
        String sql = "UPDATE filmes SET titulo = ?, categoria = ? WHERE id = ?";

        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, f.getTitulo());
            ps.setString(2, f.getCategoria());
            ps.setInt(3, f.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar filme\n" + e.getMessage());
        }
    }

    // DELETE
    public void excluir(int id) {
        String sql = "DELETE FROM filmes WHERE id = ?";

        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir filme\n" + e.getMessage());
        }
    }

    // SELECT ALL
    public List<Filme> listar() {
        List<Filme> lista = new ArrayList<>();
        String sql = "SELECT * FROM filmes ORDER BY id";

        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Filme f = new Filme();
                f.setId(rs.getInt("id"));
                f.setTitulo(rs.getString("titulo"));
                f.setCategoria(rs.getString("categoria"));

                lista.add(f);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar filmes\n" + e.getMessage());
        }

        return lista;
    }

    // SELECT BY CATEGORY
    public List<Filme> listarPorCategoria(String categoria) {
        List<Filme> lista = new ArrayList<>();
        String sql = "SELECT * FROM filmes WHERE categoria = ? ORDER BY id";

        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, categoria);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Filme f = new Filme();
                f.setId(rs.getInt("id"));
                f.setTitulo(rs.getString("titulo"));
                f.setCategoria(rs.getString("categoria"));

                lista.add(f);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar por categoria\n" + e.getMessage());
        }

        return lista;
    }
}
