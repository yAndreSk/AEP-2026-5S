package app;

import model.*;
import service.ServicoSolicitacoes;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ServicoSolicitacoes servico = new ServicoSolicitacoes();

    public static void main(String[] args) {

        int op;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 Criar");
            System.out.println("2 Listar");
            System.out.println("3 Buscar");
            System.out.println("4 Atualizar");
            System.out.println("5 Historico");
            System.out.println("0 Sair");

            op = lerInt();

            if (op == 1) criar();
            else if (op == 2) listar();
            else if (op == 3) buscar();
            else if (op == 4) atualizar();
            else if (op == 5) historico();

        } while (op != 0);
    }

    static int lerInt() {
        while (true) {
            try {
                int valor = Integer.parseInt(sc.nextLine());
                return valor;
            } catch (Exception e) {
                System.out.println("Digite um número válido:");
            }
        }
    }

    static boolean lerBoolean() {
        while (true) {
            String valor = sc.nextLine().toLowerCase();

            if (valor.equals("true") || valor.equals("sim")) return true;
            if (valor.equals("false") || valor.equals("nao")) return false;

            System.out.println("Digite sim/nao:");
        }
    }

    static Categoria escolherCategoria() {
        while (true) {
            System.out.println("Categoria:");
            System.out.println("1-Consulta | 2-Exames | 3-Fisio | 4-Urgencia | 5-Outros");

            int op = lerInt();

            if (op >= 1 && op <= 5) {
                return Categoria.values()[op - 1];
            }

            System.out.println("Opção inválida.");
        }
    }

    static Status escolherStatus() {
        while (true) {
            System.out.println("Status:");
            System.out.println("1-Triagem | 2-Execução | 3-Resolvido | 4-Encerrado");

            int op = lerInt();

            if (op >= 1 && op <= 4) {
                return Status.values()[op]; // pula ABERTO
            }

            System.out.println("Status inválido.");
        }
    }

    static void criar() {

        Categoria categoria = escolherCategoria();

        System.out.println("Descricao:");
        String desc = sc.nextLine();

        if (desc.isEmpty()) {
            System.out.println("Descricao não pode ser vazia.");
            return;
        }

        System.out.println("Local:");
        String loc = sc.nextLine();

        System.out.println("Anonimo? (sim/nao):");
        boolean anon = lerBoolean();

        Solicitacao s = servico.criar(categoria, desc, loc, anon);

        if (s != null) {
            System.out.println("Criado! Protocolo: " + s.getProtocolo());
        }
    }

    static void listar() {
        if (servico.listar().isEmpty()) {
            System.out.println("Nenhuma solicitação cadastrada.");
            return;
        }

        for (Solicitacao s : servico.listar()) {
            System.out.println(s);
        }
    }

    static void buscar() {
        System.out.println("Protocolo:");
        String p = sc.nextLine();

        Solicitacao s = servico.buscar(p);

        if (s != null) System.out.println(s);
        else System.out.println("Não encontrado.");
    }

    static void atualizar() {
        System.out.println("Protocolo:");
        String p = sc.nextLine();

        Status status = escolherStatus();

        System.out.println("Comentario:");
        String c = sc.nextLine();

        servico.atualizarStatus(p, status, c);
    }

    static void historico() {
        System.out.println("Protocolo:");
        String p = sc.nextLine();

        Solicitacao s = servico.buscar(p);

        if (s != null) {
            if (s.getHistorico().isEmpty()) {
                System.out.println("Sem histórico.");
                return;
            }

            for (HistoricoStatus h : s.getHistorico()) {
                System.out.println(h);
            }
        } else {
            System.out.println("Não encontrado.");
        }
    }
}