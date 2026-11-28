package com.growthmap.modelo;

public class SomaDasNotasEstado extends SomaDasNotas {

    public SomaDasNotasEstado(String uf) {
        super(uf);
    }

    @Override
    public Integer getCodigo() {
        return null;
    }

    @Override
    public String getNome() {
        return getUf();
    }
}