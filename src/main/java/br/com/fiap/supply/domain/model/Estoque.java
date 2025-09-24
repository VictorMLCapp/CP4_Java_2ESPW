package br.com.fiap.supply.domain.model;

public class Estoque {
    private Integer id;
    private Integer unidadeId;
    private Integer itemId;
    private Integer quantidadeAtual;
    private Integer quantidadeIdeal;

    public Estoque(Integer id, Integer unidadeId, Integer itemId, Integer quantidadeAtual, Integer quantidadeIdeal) {
        this.id=id; this.unidadeId=unidadeId; this.itemId=itemId; this.quantidadeAtual=quantidadeAtual; this.quantidadeIdeal=quantidadeIdeal;
    }
    public Integer getId(){return id;}
    public Integer getUnidadeId(){return unidadeId;}
    public Integer getItemId(){return itemId;}
    public Integer getQuantidadeAtual(){return quantidadeAtual;}
    public Integer getQuantidadeIdeal(){return quantidadeIdeal;}
    public void setQuantidadeAtual(Integer q){this.quantidadeAtual=q;}
    public void baixar(int qtd){ this.quantidadeAtual = Math.max(0, this.quantidadeAtual - qtd); }
    public void repor(int qtd){ this.quantidadeAtual = this.quantidadeAtual + qtd; }
}
