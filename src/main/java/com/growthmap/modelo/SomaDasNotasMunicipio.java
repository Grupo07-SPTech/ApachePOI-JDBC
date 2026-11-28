package com.growthmap.modelo;

public class SomaDasNotasMunicipio extends SomaDasNotas {

    private final Integer codigo;
    private final String nome;

    public SomaDasNotasMunicipio(int codigo, String nome, String uf) {
        super(uf);
        this.codigo = codigo;
        this.nome = nome;
    }

    @Override
    public Integer getCodigo() {
        return codigo;
    }

    @Override
    public String getNome() {
        return nome;
    }


}
