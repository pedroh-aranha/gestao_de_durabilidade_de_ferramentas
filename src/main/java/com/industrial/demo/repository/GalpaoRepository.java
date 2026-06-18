package com.industrial.demo.repository;

import com.industrial.demo.model.GalpaoBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class GalpaoRepository {

    public List<GalpaoBean> listarAtivos() {
        List<GalpaoBean> lista = new ArrayList<>();
        try {
            Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM galpao WHERE ativo = 1");
             
             ResultSet rs = stmt.executeQuery();
             
            while (rs.next()) {
                GalpaoBean g = new GalpaoBean();
                g.setId(rs.getLong("id"));
                g.setNome(rs.getString("nome"));
                g.setAtivo(rs.getBoolean("ativo"));
                lista.add(g);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void desativar(Long id) {
        try {
            Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement("UPDATE galpao SET ativo = 0 WHERE id = ?");
            stmt.setLong(1, id);
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void salvar(GalpaoBean g) {
        try {
            Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO galpao(nome, ativo) VALUES(?, ?)");
            stmt.setString(1, g.getNome());
            stmt.setBoolean(2, g.isAtivo());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
