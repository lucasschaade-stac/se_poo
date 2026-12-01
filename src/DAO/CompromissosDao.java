/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import interfaces.ICRUDCompromisso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

/**
 *
 * @author lucas_schaade
 */
public class CompromissosDao implements ICRUDCompromisso {

    @Override
    public Compromisso inserir(Compromisso cp) {
        String sql = "INSERT INTO tb_compromissos(id_contato, id_local, data_hora, observacao) VALUES (?, ?, ?, ?)";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setTimestamp(3, Timestamp.valueOf(cp.getDataHora()));
            stm.setString(4, cp.getObservacao());
            stm.execute();
            return cp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir compromisso: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public Compromisso alterar(Compromisso cp) {
        String sql = "UPDATE tb_compromissos SET id_contato = ?, id_local = ?, data_hora = ?, observacao = ? WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setTimestamp(3, Timestamp.valueOf(cp.getDataHora()));
            stm.setString(4, cp.getObservacao());
            stm.setInt(5, cp.getId());
            int linhas = stm.executeUpdate();
            if (linhas == 0) {
                JOptionPane.showMessageDialog(null, "Nenhum compromisso encontrado com o Id informado.");
                return null;
            }
            return cp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar compromisso: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_compromissos WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            int linhas = stm.executeUpdate();
            if (linhas == 0) {
                throw new RuntimeException("Nenhum compromisso encontrado com o Id informado.");
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    @Override
    public Compromisso consultar(int id) {
        String sql = "SELECT * FROM tb_compromissos WHERE id = ?";
        ContatoDao contatoDao = new ContatoDao();
        LocalDao localDao = new LocalDao();
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    Compromisso cp = new Compromisso();
                    cp.setId(rs.getInt("id"));
                    Contato ct = contatoDao.consultar(rs.getInt("id_contato"));
                    Local lc = localDao.consultar(rs.getInt("id_local"));
                    cp.setContato(ct);
                    cp.setLocal(lc);
                    cp.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
                    cp.setObservacao(rs.getString("observacao"));
                    return cp;
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar compromisso: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> lista = new ArrayList<>();
        String sql = "SELECT * FROM tb_compromissos ORDER BY data_hora";
        ContatoDao contatoDao = new ContatoDao();
        LocalDao localDao = new LocalDao();
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                Compromisso cp = new Compromisso();
                cp.setId(rs.getInt("id"));
                Contato ct = contatoDao.consultar(rs.getInt("id_contato"));
                Local lc = localDao.consultar(rs.getInt("id_local"));
                cp.setContato(ct);
                cp.setLocal(lc);
                cp.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
                cp.setObservacao(rs.getString("observacao"));
                lista.add(cp);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar compromissos: " + ex.getMessage());
        }
        return lista;
    }
}
