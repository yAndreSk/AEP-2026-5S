package service;

import model.*;
import java.util.*;
public class ServicoSolicitacoes {

    private List<Solicitacao> listaSolicitacoes = new ArrayList<>();

    public Solicitacao criar(Categoria categoria, String desc, String local, boolean anon) {

        if (desc == null || desc.isEmpty()) {
            System.out.println("Descrição obrigatória.");
            return null;
        }

        if (anon && (local == null || local.isEmpty())) {
            System.out.println("Anonimo precisa informar local.");
            return null;
        }

        Solicitacao s = new Solicitacao(categoria, desc, local, anon);
        listaSolicitacoes.add(s);

        ordenar();

        return s;
    }

    public List<Solicitacao> listar() {
        return listaSolicitacoes;
    }

    public Solicitacao buscar(String protocolo) {
        for (Solicitacao s : listaSolicitacoes) {
            if (s.getProtocolo().equals(protocolo)) {
                return s;
            }
        }
        return null;
    }

    public void atualizarStatus(String protocolo, Status novo, String comentario) {

        Solicitacao s = buscar(protocolo);

        if (s == null) {
            System.out.println("Não achei esse protocolo.");
            return;
        }

        s.setStatus(novo);
        s.adicionarHistorico("Atendente", comentario);
    }

    private void ordenar() {
        listaSolicitacoes.sort((a, b) -> b.getPrioridade() - a.getPrioridade());
    }
}