package com.industrial.demo.repository;

import com.industrial.demo.model.FerramentaBean;
import com.industrial.demo.model.GalpaoBean;
import com.industrial.demo.model.UsuarioBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class FerramentasRepository {

    private FerramentaBean mapear(ResultSet rs) throws SQLException {
        FerramentaBean f = new FerramentaBean();
        f.setId(rs.getLong("id"));
        f.setNome(rs.getString("nome"));
        f.setHorasUso(rs.getInt("horas_uso"));
        f.setVidaUtilMaxima(rs.getInt("vida_util_maxima"));
        f.setStatus(rs.getString("status"));

        GalpaoBean g = new GalpaoBean();
        g.setId(rs.getLong("id_galpao"));
        f.setGalpao(g);

        UsuarioBean u = new UsuarioBean();
        u.setId(rs.getLong("id_usuario_responsavel"));
        f.setResponsavel(u);

        return f;
    }

    public int novaferramenta(FerramentaBean f) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO tb_ferramenta"
                    + "(nome, horas_uso, vida_util_maxima, status, id_galpao, id_usuario_responsavel)"
                    + " VALUES (?, ?, ?, ?, ?, ?)");
            stmt.setString(1, f.getNome());
            stmt.setInt(2, f.getHorasUso());
            stmt.setInt(3, f.getVidaUtilMaxima());
            stmt.setString(4, f.getStatus() != null ? f.getStatus() : "Em funcionamento");
            stmt.setLong(5, f.getGalpao().getId());
            stmt.setLong(6, f.getResponsavel().getId());
            return stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<FerramentaBean> listaFerrametas() {
        List<FerramentaBean> lista = new ArrayList<>();
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("SELECT f.*, g.nome AS galpao_nome, u.login AS responsavel_login "
                    + "FROM tb_ferramenta f "
                    + "LEFT JOIN galpao g ON f.id_galpao = g.id "
                    + "LEFT JOIN usuario u ON f.id_usuario_responsavel = u.id");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                FerramentaBean f = new FerramentaBean();
                f.setId(rs.getLong("id"));
                f.setNome(rs.getString("nome"));
                f.setHorasUso(rs.getInt("horas_uso"));
                f.setVidaUtilMaxima(rs.getInt("vida_util_maxima"));
                f.setStatus(rs.getString("status"));

                GalpaoBean g = new GalpaoBean();
                g.setId(rs.getLong("id_galpao"));
                g.setNome(rs.getString("galpao_nome"));
                f.setGalpao(g);

                UsuarioBean u = new UsuarioBean();
                u.setId(rs.getLong("id_usuario_responsavel"));
                u.setLogin(rs.getString("responsavel_login"));
                f.setResponsavel(u);

                lista.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public FerramentaBean buscarPorId(Long id) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("SELECT f.*, g.nome AS galpao_nome, u.login AS responsavel_login "
                    + "FROM tb_ferramenta f "
                    + "LEFT JOIN galpao g ON f.id_galpao = g.id "
                    + "LEFT JOIN usuario u ON f.id_usuario_responsavel = u.id "
                    + "WHERE f.id = ?");
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                FerramentaBean f = new FerramentaBean();
                f.setId(rs.getLong("id"));
                f.setNome(rs.getString("nome"));
                f.setHorasUso(rs.getInt("horas_uso"));
                f.setVidaUtilMaxima(rs.getInt("vida_util_maxima"));
                f.setStatus(rs.getString("status"));

                GalpaoBean g = new GalpaoBean();
                g.setId(rs.getLong("id_galpao"));
                g.setNome(rs.getString("galpao_nome"));
                f.setGalpao(g);

                UsuarioBean u = new UsuarioBean();
                u.setId(rs.getLong("id_usuario_responsavel"));
                u.setLogin(rs.getString("responsavel_login"));
                f.setResponsavel(u);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void editar(FerramentaBean f) {

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("UPDATE tb_ferramenta SET"
                    + " nome=?, horas_uso=?, vida_util_maxima=?, status=?, id_galpao=?, id_usuario_responsavel=? WHERE id=?");
            stmt.setString(1, f.getNome());
            stmt.setInt(2, f.getHorasUso());
            stmt.setInt(3, f.getVidaUtilMaxima());
            stmt.setString(4, f.getStatus());
            stmt.setLong(5, f.getGalpao().getId());
            stmt.setLong(6, f.getResponsavel().getId());
            stmt.setLong(7, f.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void atualizarStatus(Long id, String status) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("UPDATE tb_ferramenta SET status = ? WHERE id = ?");
            stmt.setString(1, status);
            stmt.setLong(2, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletebyid(Long id) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM tb_ferramenta WHERE id = ?");
            stmt.setLong(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
