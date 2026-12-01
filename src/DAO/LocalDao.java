package DAO;

import entidades.Local;
import interfaces.ICRUDLocal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class LocalDao implements ICRUDLocal {

    @Override
    public Local inserir(Local lc) {
        String sql = "INSERT INTO tb_locais(nome, endereco, nomeResponsavel, celularResponsavel, emailResponsavel) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getNomeResponsavel());
            stm.setString(4, lc.getCelularResponsavel());
            stm.setString(5, lc.getEmailResponsavel());
            stm.execute();
            return lc;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir local: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public Local alterar(Local lc) {
        String sql = "UPDATE tb_locais SET nome = ?, endereco = ?, nomeResponsavel = ?, celularResponsavel = ?, emailResponsavel = ? WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getNomeResponsavel());
            stm.setString(4, lc.getCelularResponsavel());
            stm.setString(5, lc.getEmailResponsavel());
            stm.setInt(6, lc.getId());
            int linhas = stm.executeUpdate();
            if (linhas == 0) {
                JOptionPane.showMessageDialog(null, "Nenhum local encontrado com o Id informado.");
                return null;
            }
            return lc;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar local: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_locais WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            int linhas = stm.executeUpdate();
            if (linhas == 0) {
                throw new RuntimeException("Nenhum local encontrado com o Id informado.");
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    @Override
    public Local consultar(int id) {
        String sql = "SELECT * FROM tb_locais WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    Local lc = new Local();
                    lc.setId(rs.getInt("id"));
                    lc.setNome(rs.getString("nome"));
                    lc.setEndereco(rs.getString("endereco"));
                    lc.setNomeResponsavel(rs.getString("nomeResponsavel"));
                    lc.setCelularResponsavel(rs.getString("celularResponsavel"));
                    lc.setEmailResponsavel(rs.getString("emailResponsavel"));
                    return lc;
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar local: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Local> consultar() {
        List<Local> lista = new ArrayList<>();
        String sql = "SELECT * FROM tb_locais ORDER BY id";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                Local lc = new Local();
                lc.setId(rs.getInt("id"));
                lc.setNome(rs.getString("nome"));
                lc.setEndereco(rs.getString("endereco"));
                lc.setNomeResponsavel(rs.getString("nomeResponsavel"));
                lc.setCelularResponsavel(rs.getString("celularResponsavel"));
                lc.setEmailResponsavel(rs.getString("emailResponsavel"));
                lista.add(lc);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar locais: " + ex.getMessage());
        }
        return lista;
    }
}
