package br.com.fiap.supply.domain.service;

import br.com.fiap.supply.domain.model.*;
import br.com.fiap.supply.domain.repository.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ConsumoService {
    private final EstoqueRepository estoqueRepo;
    private final ApontamentoConsumoRepository apontRepo;
    private final ItemRepository itemRepo;

    public ConsumoService(EstoqueRepository estoqueRepo, ApontamentoConsumoRepository apontRepo, ItemRepository itemRepo) {
        this.estoqueRepo = estoqueRepo; this.apontRepo = apontRepo; this.itemRepo = itemRepo;
    }

    public void registrarConsumo(int unidadeId, int itemId, int quantidade, String responsavel) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade inválida");
        Estoque est = estoqueRepo.findByUnidadeAndItem(unidadeId, itemId)
                .orElseThrow(() -> new IllegalStateException("Estoque não encontrado para a unidade/item"));
        if (est.getQuantidadeAtual() < quantidade)
            throw new IllegalStateException("Quantidade indisponível (possível discrepância)");
        est.baixar(quantidade);
        estoqueRepo.update(est);
        apontRepo.save(ApontamentoConsumo.novo(unidadeId, itemId, quantidade, responsavel));
    }

    public boolean ultrapassaEstoqueMinimo(int unidadeId, int itemId) {
        var est = estoqueRepo.findByUnidadeAndItem(unidadeId, itemId).orElseThrow();
        var item = itemRepo.findById(itemId).orElseThrow();
        return est.getQuantidadeAtual() < item.getEstoqueMinimoGlobal();
    }

    public BigDecimal consumoMedioDiario(int itemId, int unidadeId, LocalDate ini, LocalDate fim) {
        var lista = apontRepo.findByItemUnidadePeriodo(itemId, unidadeId, ini, fim);
        int dias = Math.max(1, (int)(fim.toEpochDay() - ini.toEpochDay()) + 1);
        int total = lista.stream().mapToInt(ApontamentoConsumo::getQuantidade).sum();
        return BigDecimal.valueOf(total).divide(BigDecimal.valueOf(dias), 2, RoundingMode.HALF_UP);
    }

    public int sugerirReposicao(int unidadeId, int itemId) {
        var est = estoqueRepo.findByUnidadeAndItem(unidadeId, itemId).orElseThrow();
        return Math.max(0, est.getQuantidadeIdeal() - est.getQuantidadeAtual());
    }

    public List<Integer> itensSemApontamentoNoPeriodo(int unidadeId, LocalDate ini, LocalDate fim) {
        var ap = apontRepo.findByUnidadePeriodo(unidadeId, ini, fim);
        var apontados = ap.stream().map(ApontamentoConsumo::getItemId).collect(Collectors.toSet());
        var estq = estoqueRepo.findByUnidade(unidadeId);
        List<Integer> sem = new ArrayList<>();
        for (var e : estq) if (!apontados.contains(e.getItemId())) sem.add(e.getItemId());
        return sem;
    }
}
