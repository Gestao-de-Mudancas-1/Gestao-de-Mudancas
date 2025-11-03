package model;

import java.time.LocalDate;

public class Etapa {
    private int id;
    private int mudancaId;
    private String descricao;
    private LocalDate dataPrevista;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMudancaId() { return mudancaId; }
    public void setMudancaId(int mudancaId) { this.mudancaId = mudancaId; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDate getDataPrevista() { return dataPrevista; }
    public void setDataPrevista(LocalDate dataPrevista) { this.dataPrevista = dataPrevista; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

