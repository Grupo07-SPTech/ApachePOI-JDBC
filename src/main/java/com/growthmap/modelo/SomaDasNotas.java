package com.growthmap.modelo;

public abstract class SomaDasNotas {

    private String uf;

    private double somaCn;
    private double somaCh;
    private double somaLc;
    private double somaMt;
    private double somaRedacao;
    private int quantidade;

    public SomaDasNotas(String uf) {
        this.uf = uf;
    }



    public void adicionar(double cn, double ch, double lc, double mt, double redacao) {
        somaCn += cn;
        somaCh += ch;
        somaLc += lc;
        somaMt += mt;
        somaRedacao += redacao;
        quantidade++;
    }

    public String getUf() {
        return uf;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public Double getMediaCn() {
        return media(somaCn);
    }

    public Double getMediaCh() {
        return media(somaCh);
    }

    public Double getMediaLc() {
        return media(somaLc);
    }

    public Double getMediaMt() {
        return media(somaMt);
    }

    public Double getMediaRedacao() {
        return media(somaRedacao);
    }

    private Double media(double soma) {
        if (quantidade == 0){
            return 0.0;
        }
        return Math.round(soma / quantidade * 100.0) / 100.0;
    }

    public abstract Integer getCodigo();

    public abstract String getNome();
}
