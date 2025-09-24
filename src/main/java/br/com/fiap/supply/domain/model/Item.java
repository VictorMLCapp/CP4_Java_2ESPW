package br.com.fiap.supply.domain.model;

public class Item {
    private Integer id;
    private String nome;
    private String categoria;
    private String unidadeMedida;
    private Integer estoqueMinimoGlobal;

    public Item(Integer id, String nome, String categoria, String unidadeMedida, Integer estoqueMinimoGlobal) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.unidadeMedida = unidadeMedida;
        this.estoqueMinimoGlobal = estoqueMinimoGlobal;
    }
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getUnidadeMedida() { return unidadeMedida; }
    public void setUnidadeMedida(String unidadeMedida) { this.unidadeMedida = unidadeMedida; }
    public Integer getEstoqueMinimoGlobal() { return estoqueMinimoGlobal; }
    public void setEstoqueMinimoGlobal(Integer estoqueMinimoGlobal) { this.estoqueMinimoGlobal = estoqueMinimoGlobal; }

    @Override public String toString() {
        return "Item{" + "id=" + id + ", nome='" + nome + "'}";
    }
}
