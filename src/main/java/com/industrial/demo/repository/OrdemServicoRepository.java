package com.industrial.demo.repository;

import com.industrial.demo.model.OrdemServicoBean;
import com.industrial.demo.model.UsuarioBean;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class OrdemServicoRepository {

    @Autowired
    private FerramentasRepository ferramentasRepo;

    public void abrirOrdem(OrdemServicoBean os) {

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO ordem_servico(id_ferramenta, id_usuario_tecnico, descricao, data_abertura, status) VALUES (?,?,?,?,?)");
            stmt.setLong(1, os.getIdFerramenta());
            stmt.setLong(2, os.getTecnico().getId());
            stmt.setString(3, os.getDescricao());
            stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setString(5, "Aberta");
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }

        ferramentasRepo.atualizarStatus(os.getIdFerramenta(), "Parada");
    }

    public void encerrarOrdem(Long idOrdem, Long idFerramenta) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("UPDATE ordem_servico SET status='Encerrada', data_fechamento=? WHERE id=?");
            
            stmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(2, idOrdem);
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }

        ferramentasRepo.atualizarStatus(idFerramenta, "Em funcionamento");
    }

    public List<OrdemServicoBean> listarPorFerramenta(Long idFerramenta) {
        List<OrdemServicoBean> lista = new ArrayList<>();
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("SELECT os.*, u.login FROM ordem_servico os " +
                     "INNER JOIN usuario u ON os.id_usuario_tecnico = u.id " +
                     "WHERE os.id_ferramenta = ? ORDER BY os.data_abertura DESC");
            stmt.setLong(1, idFerramenta);
            
            ResultSet rs = stmt.executeQuery();
                
                while(rs.next()) {
                    OrdemServicoBean os = new OrdemServicoBean();
                    os.setId(rs.getLong("id"));
                    os.setIdFerramenta(rs.getLong("id_ferramenta"));
                    os.setDescricao(rs.getString("descricao"));
                    os.setStatus(rs.getString("status"));

                    Timestamp abertura = rs.getTimestamp("data_abertura");
                    if (abertura != null) os.setDataAbertura(abertura.toLocalDateTime());
                    Timestamp fechamento = rs.getTimestamp("data_fechamento");
                    if (fechamento != null) os.setDataFechamento(fechamento.toLocalDateTime());

                    UsuarioBean tecnico = new UsuarioBean();
                    tecnico.setId(rs.getLong("id_usuario_tecnico"));
                    tecnico.setLogin(rs.getString("login"));
                    os.setTecnico(tecnico);

                    lista.add(os);
                
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<OrdemServicoBean> listarAbertas() {
        List<OrdemServicoBean> lista = new ArrayList<>();
        try {
            Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement("SELECT os.*, u.login FROM ordem_servico os " +
                     "INNER JOIN usuario u ON os.id_usuario_tecnico = u.id " +
                     "WHERE os.status = 'Aberta'");
             
             ResultSet rs = stmt.executeQuery();
             
            while (rs.next()) {
                OrdemServicoBean os = new OrdemServicoBean();
                os.setId(rs.getLong("id"));
                os.setIdFerramenta(rs.getLong("id_ferramenta"));
                os.setDescricao(rs.getString("descricao"));
                os.setStatus(rs.getString("status"));
                Timestamp abertura = rs.getTimestamp("data_abertura");
                if (abertura != null) os.setDataAbertura(abertura.toLocalDateTime());
                UsuarioBean tecnico = new UsuarioBean();
                tecnico.setId(rs.getLong("id_usuario_tecnico"));
                tecnico.setLogin(rs.getString("login"));
                os.setTecnico(tecnico);
                lista.add(os);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
