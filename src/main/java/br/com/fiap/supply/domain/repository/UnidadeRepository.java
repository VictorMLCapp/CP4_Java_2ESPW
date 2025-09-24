package br.com.fiap.supply.domain.repository;
import br.com.fiap.supply.domain.model.Unidade;
import java.util.*;
public interface UnidadeRepository {
    Optional<Unidade> findById(int id);
    List<Unidade> findAll();
    void save(Unidade u);
    void delete(int id);
}