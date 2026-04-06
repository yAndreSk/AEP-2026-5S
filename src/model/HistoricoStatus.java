package model;

import java.time.LocalDateTime;

public class HistoricoStatus {

    private LocalDateTime data;
    private String responsavel;
    private String comentario;
    private Status status;

    public HistoricoStatus(String responsavel, String comentario, Status status) {
        this.data = LocalDateTime.now();
        this.responsavel = responsavel;
        this.comentario = comentario;
        this.status = status;
    }

    @Override
    public String toString() {
        return data + " - " + status + " - " + comentario;
    }
}