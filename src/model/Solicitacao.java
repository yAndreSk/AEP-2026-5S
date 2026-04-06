package model;

import java.util.*;

public class Solicitacao {

    private String protocolo;
    private Categoria categoria;
    private String descricao;
    private String localizacao;
    private boolean anonimo;
    private Status status;
    private int prioridade;

    private List<HistoricoStatus> historico = new ArrayList<>();

    public Solicitacao(Categoria categoria, String descricao, String localizacao, boolean anonimo) {
        this.protocolo = UUID.randomUUID().toString().substring(0, 8);
        this.categoria = categoria;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.anonimo = anonimo;

        this.status = Status.ABERTO;
        this.prioridade = calcularPrioridade();

        adicionarHistorico("Sistema", "Criado");
    }

    private int calcularPrioridade() {
        if (descricao.toLowerCase().contains("avc")) return 4;
        if (categoria == Categoria.URGENCIA) return 3;
        if (categoria == Categoria.EXAMES) return 2;
        return 1;
    }

    public void adicionarHistorico(String resp, String comentario) {
        historico.add(new HistoricoStatus(resp, comentario, status));
    }

    // getters básicos
    public String getProtocolo() { return protocolo; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public int getPrioridade() { return prioridade; }
    public List<HistoricoStatus> getHistorico() { return historico; }

    @Override
    public String toString() {
        return "\nProtocolo: " + protocolo +
                "\nCategoria: " + categoria +
                "\nStatus: " + status +
                "\nPrioridade: " + prioridade +
                "\nLocal: " + localizacao +
                "\nAnonimo: " + anonimo +
                "\nDescricao: " + descricao;
    }
}