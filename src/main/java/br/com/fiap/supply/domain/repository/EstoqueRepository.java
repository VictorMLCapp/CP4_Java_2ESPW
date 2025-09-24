package br.com.fiap.supply.domain.repository;
import br.com.fiap.supply.domain.model.Estoque;
import java.util.*;
public interface EstoqueRepository {
    Optional<Estoque> findByUnidadeAndItem(int unidadeId, int itemId);
    void save(Estoque e);
    void update(Estoque e);
    List<Estoque> findByUnidade(int unidadeId);
}