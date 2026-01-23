package br.com.talles.finance_control_api.exception;

import java.util.List;

public class ApiError {

    private int status;
    private String erro;
    private List<String> mensagens;

    public ApiError(int status, String erro, List<String> mensagens) {
        this.status = status;
        this.erro = erro;
        this.mensagens = mensagens;
    }

    public int getStatus() {
        return status;
    }

    public String getErro() {
        return erro;
    }

    public List<String> getMensagens() {
        return mensagens;
    }
}
