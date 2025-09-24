package br.com.fiap.supply.infra.repository;

import br.com.fiap.supply.domain.model.Estoque;
import br.com.fiap.supply.domain.repository.EstoqueRepository;
import br.com.fiap.supply.infra.db.ConnectionFactory;

import java.sql.*;
import java.util.*;

public class JdbcEstoqueRepository implements EstoqueRepository {
    private Estoque map(ResultSet rs) throws SQLException {
        return new Estoque(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getInt(4), rs.getInt(5));
    }
    @Override
    public Optional<Estoque> findByUnidadeAndItem(int unidadeId, int itemId) {
        String sql = "SELECT id, unidade_id, item_id, quantidade_atual, quantidade_ideal FROM estoque WHERE unidade_id=? AND item_id=?";
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, unidadeId);
            ps.setInt(2, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override
    public void save(Estoque e) {
        String sql = "INSERT INTO estoque (unidade_id, item_id, quantidade_atual, quantidade_ideal) VALUES (?, ?, ?, ?)";
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getUnidadeId());
            ps.setInt(2, e.getItemId());
            ps.setInt(3, e.getQuantidadeAtual());
            ps.setInt(4, e.getQuantidadeIdeal());
            ps.executeUpdate();
        } catch (SQLException ex) { throw new RuntimeException(ex); }
    }
    @Override
    public void update(Estoque e) {
        String sql = "UPDATE estoque SET quantidade_atual=?, quantidade_ideal=? WHERE id=?";
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getQuantidadeAtual());
            ps.setInt(2, e.getQuantidadeIdeal());
            ps.setInt(3, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) { throw new RuntimeException(ex); }
    }
    @Override
    public List<Estoque> findByUnidade(int unidadeId) {
        String sql = "SELECT id, unidade_id, item_id, quantidade_atual, quantidade_ideal FROM estoque WHERE unidade_id=? ORDER BY item_id";
        List<Estoque> out = new ArrayList<>();
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, unidadeId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
            return out;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
