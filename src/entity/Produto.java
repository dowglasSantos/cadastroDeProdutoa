package entity;

import anotations.GetCodigoAnotation;
import interfacesDAO.ICodigoDoProduto;

public class Produto implements ICodigoDoProduto {
    private String nome;

    @GetCodigoAnotation()
    private String ean;

    public Produto() {}

    public Produto(String nome, String ean) {
        this.nome = nome;
        this.ean = ean;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setEan(String ean) {
        this.ean = ean;
    }

    public String getEan() {
        return ean;
    }

    @Override
    public String getCodigoDoProduto() {
        return getEan();
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", ean='" + ean + '\'' +
                '}';
    }
}
