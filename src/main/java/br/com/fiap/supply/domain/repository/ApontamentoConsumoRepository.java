package br.com.fiap.supply.domain.repository;
import br.com.fiap.supply.domain.model.ApontamentoConsumo;
import java.time.LocalDate;
import java.util.*;
public interface ApontamentoConsumoRepository {
    void save(ApontamentoConsumo a);
    List<ApontamentoConsumo> findByItemUnidadePeriodo(int itemId, int unidadeId, LocalDate ini, LocalDate fim);
    List<ApontamentoConsumo> findByUnidadePeriodo(int unidadeId, LocalDate ini, LocalDate fim);
}