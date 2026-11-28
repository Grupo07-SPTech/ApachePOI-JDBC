package com.growthmap.logs;

import org.springframework.jdbc.core.JdbcTemplate;

public class LogSistema {
    private final JdbcTemplate banco;
    private static final int TAMANHO_MAX_ACAO = 255;

    public LogSistema(JdbcTemplate banco) {
        this.banco = banco;
    }

    public void registrar(int idUsuario, String acao) {
        banco.update(
                "INSERT INTO logs_sistema (id_usuario, acao, dataHora) VALUES (?, ?, NOW())",
                idUsuario, acao);
    }

    private String limitarTamanho(String valor, int limite) {
        if (valor == null) {
            return null;
        }
        return valor.length() > limite ? valor.substring(0, limite) : valor;
    }
}
