package br.com.fiap.supply.infra.repository;

import br.com.fiap.supply.domain.model.Item;
import br.com.fiap.supply.domain.repository.ItemRepository;
import br.com.fiap.supply.infra.db.ConnectionFactory;

import java.sql.*;
import java.util.*;

public class JdbcItemRepository implements ItemRepository {
    @Override
    public Optional<Item> findById(int id) {
        String sql = "SELECT id, nome, categoria, unidade_medida, estoque_minimo_global FROM item WHERE id=?";
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1,id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(map(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    private Item map(ResultSet rs) throws SQLException {
        return new Item(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5));
    }
    @Override
    public List<Item> findAll() {
        String sql = "SELECT id, nome, categoria, unidade_medida, estoque_minimo_global FROM item ORDER BY nome";
        List<Item> out = new ArrayList<>();
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override
    public void save(Item i) {
        String sql = "INSERT INTO item (nome, categoria, unidade_medida, estoque_minimo_global) VALUES (?, ?, ?, ?)";
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getNome());
            ps.setString(2, i.getCategoria());
            ps.setString(3, i.getUnidadeMedida());
            ps.setInt(4, i.getEstoqueMinimoGlobal());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override
    public void update(Item i) {
        String sql = "UPDATE item SET nome=?, categoria=?, unidade_medida=?, estoque_minimo_global=? WHERE id=?";
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getNome());
            ps.setString(2, i.getCategoria());
            ps.setString(3, i.getUnidadeMedida());
            ps.setInt(4, i.getEstoqueMinimoGlobal());
            ps.setInt(5, i.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override
    public void delete(int id) {
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement("DELETE FROM item WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
