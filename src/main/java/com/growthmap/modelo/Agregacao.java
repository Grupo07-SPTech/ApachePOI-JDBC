package com.growthmap.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Agregacao {

    private int ano;
    private List<SomaDasNotasMunicipio> municipios = new ArrayList<>();
    private List<SomaDasNotasEstado> estados = new ArrayList<>();
    private int totalParticipantes = 0;

    public Agregacao(int ano) {
        this.ano = ano;
    }

    public int getAno() {
        return ano;
    }

    public void adicionar(int coMunicipio, String nomeMunicipio, String uf, double cn, double ch, double lc, double mt, double redacao) {
        buscarOuCriarMunicipio(coMunicipio, nomeMunicipio, uf).adicionar(cn, ch, lc, mt, redacao);
        buscarOuCriarEstado(uf).adicionar(cn, ch, lc, mt, redacao);
        totalParticipantes++;
    }

    public List<SomaDasNotasMunicipio> getMunicipios() {
        return municipios;
    }

    public List<SomaDasNotasEstado> getEstados() {
        return estados;
    }

    public int getTotalParticipantes() {
        return totalParticipantes;
    }

    private SomaDasNotasMunicipio buscarOuCriarMunicipio(int coMunicipio, String nome, String uf) {
        for (SomaDasNotasMunicipio municipio : municipios) {
            if (Objects.equals(municipio.getCodigo(), coMunicipio)) {
                return municipio;
            }
        }

        SomaDasNotasMunicipio novo = new SomaDasNotasMunicipio(coMunicipio, nome, uf);
        municipios.add(novo);
        return novo;
    }

    private SomaDasNotasEstado buscarOuCriarEstado(String uf) {
        for (SomaDasNotasEstado estado : estados) {
            if (Objects.equals(estado.getUf(), uf)) {
                return estado;
            }
        }
        SomaDasNotasEstado novo = new SomaDasNotasEstado(uf);
        estados.add(novo);
        return novo;
    }
}
