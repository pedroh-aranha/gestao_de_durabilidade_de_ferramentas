/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.industrial.demo.repository;

import com.industrial.demo.model.FerramentaBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Aluno
 */
@Repository
public class FerramentasRepository {

    public int novaferramenta(FerramentaBean ferramenta) {
        int linhas = 0;
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;

            stmt = conn.prepareStatement("insert into tb_ferramenta(nome, horas_uso, vida_util_maxima) values (?, ?, ?)");
            stmt.setString(1, ferramenta.getNome());
            stmt.setInt(2, ferramenta.getHorasUso());
            stmt.setInt(3, ferramenta.getVidaUtilMaxima());

            linhas = stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return linhas;
    }

    public List<FerramentaBean> listaFerrametas() {
        List<FerramentaBean> listaFerramentas = new ArrayList<>();
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;

            stmt = conn.prepareStatement("select * from tb_ferramenta");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                FerramentaBean tool = new FerramentaBean();
                tool.setId(rs.getInt("id"));
                tool.setNome(rs.getString("nome"));
                tool.setHorasUso(rs.getInt("horas_uso"));
                tool.setVidaUtilMaxima(rs.getInt("vida_util_maxima"));

                listaFerramentas.add(tool);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaFerramentas;
    }

    public void deletebyid(int id) {
        int linhas = 0;
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;

            stmt = conn.prepareStatement("delete from tb_ferramenta where id = ?");
            stmt.setInt(1, id);
            linhas = stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }

    public void editar(FerramentaBean tool) {
        int linhas = 0;
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;

            stmt = conn.prepareStatement("update tb_ferramenta set nome = ?, horas_uso = ?, vida_util_maxima = ? where id = ?");

            stmt.setString(1, tool.getNome());
            stmt.setInt(2, tool.getHorasUso());
            stmt.setInt(3, tool.getVidaUtilMaxima());
            stmt.setInt(4, tool.getId());

            linhas = stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public FerramentaBean buscarPorId(int id) {
        String sql = "select * from tb_ferramenta where id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    FerramentaBean tool = new FerramentaBean();
                    tool.setId(rs.getInt("id"));
                    tool.setNome(rs.getString("nome"));
                    tool.setHorasUso(rs.getInt("horas_uso"));
                    tool.setVidaUtilMaxima(rs.getInt("vida_util_maxima"));
                    return tool;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
