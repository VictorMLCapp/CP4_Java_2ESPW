package br.com.fiap.supply.infra.repository;

import br.com.fiap.supply.domain.model.ApontamentoConsumo;
import br.com.fiap.supply.domain.repository.ApontamentoConsumoRepository;
import br.com.fiap.supply.infra.db.ConnectionFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class JdbcApontamentoConsumoRepository implements ApontamentoConsumoRepository {
    private ApontamentoConsumo map(ResultSet rs) throws SQLException {
        return new ApontamentoConsumo(
                rs.getInt("id"),
                rs.getInt("unidade_id"),
                rs.getInt("item_id"),
                rs.getInt("quantidade"),
                rs.getTimestamp("data_hora").toLocalDateTime(),
                rs.getString("responsavel")
        );
    }
    @Override
    public void save(ApontamentoConsumo a) {
        String sql = "INSERT INTO apontamento_consumo (unidade_id, item_id, quantidade, data_hora, responsavel) VALUES (?,?,?,?,?)";
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, a.getUnidadeId());
            ps.setInt(2, a.getItemId());
            ps.setInt(3, a.getQuantidade());
            ps.setTimestamp(4, Timestamp.valueOf(a.getDataHora()));
            ps.setString(5, a.getResponsavel());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<ApontamentoConsumo> findByItemUnidadePeriodo(int itemId, int unidadeId, LocalDate ini, LocalDate fim) {
        String sql = "SELECT * FROM apontamento_consumo WHERE item_id=? AND unidade_id=? AND date(data_hora) BETWEEN ? AND ? ORDER BY data_hora";
        List<ApontamentoConsumo> out = new ArrayList<>();
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ps.setInt(2, unidadeId);
            ps.setString(3, ini.toString());
            ps.setString(4, fim.toString());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return out;
    }

    @Override
    public List<ApontamentoConsumo> findByUnidadePeriodo(int unidadeId, LocalDate ini, LocalDate fim) {
        String sql = "SELECT * FROM apontamento_consumo WHERE unidade_id=? AND date(data_hora) BETWEEN ? AND ?";
        List<ApontamentoConsumo> out = new ArrayList<>();
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, unidadeId);
            ps.setString(2, ini.toString());
            ps.setString(3, fim.toString());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return out;
    }
}
