package br.com.fiap.supply.infra.repository;

import br.com.fiap.supply.domain.model.Unidade;
import br.com.fiap.supply.domain.repository.UnidadeRepository;
import br.com.fiap.supply.infra.db.ConnectionFactory;

import java.sql.*;
import java.util.*;

public class JdbcUnidadeRepository implements UnidadeRepository {
    private Unidade map(ResultSet rs) throws SQLException {
        return new Unidade(rs.getInt(1), rs.getString(2), rs.getString(3));
    }
    @Override
    public Optional<Unidade> findById(int id) {
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement("SELECT id, nome, sigla FROM unidade WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override
    public List<Unidade> findAll() {
        List<Unidade> out = new ArrayList<>();
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement("SELECT id, nome, sigla FROM unidade ORDER BY nome");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override
    public void save(Unidade u) {
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement("INSERT INTO unidade (nome, sigla) VALUES (?, ?)")) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getSigla());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override
    public void delete(int id) {
        try (Connection c = ConnectionFactory.get();
             PreparedStatement ps = c.prepareStatement("DELETE FROM unidade WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
