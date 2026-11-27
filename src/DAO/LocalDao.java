package DAO;

import entidades.Local;
import interfaces.ICRUDLocal;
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
        try {
            String sql =  "insert into tb_locais(nome, endereco, nomeResponsavel, celularResponsavel, emailResponsavel)values(?,?,?,?,?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getNomeResponsavel());
            stm.setString(4, lc.getCelularResponsavel());
            stm.setString(5, lc.getEmailResponsavel());
            stm.execute();
            return lc;
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }        
    }

    @Override
    public Local alterar(Local lc) {
        try {
            String sql = "update tb_locais set nome = ?, endereco = ?, nomeResponsavel = ?, celularResponsavel = ?, emailResponsavel = ? where id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getNomeResponsavel());
            stm.setString(4, lc.getCelularResponsavel());
            stm.setString(5, lc.getEmailResponsavel());
            stm.setInt(6, lc.getId());
            stm.execute();
            return lc;
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }             
    }

    @Override
    public void deletar(int id) {
        try {
            String sql = "delete from tb_locais where id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            stm.execute();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    @Override
    public Local consultar(int id) {
        Local lc = new Local();
        try {
            String sql = "select * from tb_locais where id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            
            if (rs.next()) {
                lc.setId(rs.getInt("id"));
                lc.setNome(rs.getString("nome"));
                lc.setEndereco(rs.getString("endereco"));
                lc.setNomeResponsavel(rs.getString("nomeResponsavel"));
                lc.setCelularResponsavel(rs.getString("celularResponsavel"));
                lc.setEmailResponsavel(rs.getString("emailResponsavel"));
                return lc;
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Local> consultar() {        
        List<Local> lista = new ArrayList<>();
        try {
            String sql = "select * from tb_locais";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            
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
            throw new RuntimeException(ex.getMessage());           
        }
        return lista;
    }         
}
