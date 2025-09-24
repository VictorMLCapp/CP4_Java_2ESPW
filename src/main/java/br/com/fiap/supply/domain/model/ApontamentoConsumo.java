package br.com.fiap.supply.domain.model;

import java.time.LocalDateTime;

public class ApontamentoConsumo {
    private Integer id;
    private Integer unidadeId;
    private Integer itemId;
    private Integer quantidade;
    private LocalDateTime dataHora;
    private String responsavel;

    public ApontamentoConsumo(Integer id, Integer unidadeId, Integer itemId, Integer quantidade, LocalDateTime dataHora, String responsavel) {
        this.id=id; this.unidadeId=unidadeId; this.itemId=itemId; this.quantidade=quantidade; this.dataHora=dataHora; this.responsavel=responsavel;
    }
    public static ApontamentoConsumo novo(Integer unidadeId, Integer itemId, Integer quantidade, String responsavel){
        return new ApontamentoConsumo(null, unidadeId, itemId, quantidade, LocalDateTime.now(), responsavel);
    }
    public Integer getId(){return id;}
    public Integer getUnidadeId(){return unidadeId;}
    public Integer getItemId(){return itemId;}
    public Integer getQuantidade(){return quantidade;}
    public LocalDateTime getDataHora(){return dataHora;}
    public String getResponsavel(){return responsavel;}
}
