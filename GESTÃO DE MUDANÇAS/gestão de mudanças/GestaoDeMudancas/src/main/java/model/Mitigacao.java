package model;

public class Mitigacao {
    private int id;
    private int riscoId;
    private String medida;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getRiscoId() { return riscoId; }
    public void setRiscoId(int riscoId) { this.riscoId = riscoId; }

    public String getMedida() { return medida; }
    public void setMedida(String medida) { this.medida = medida; }
}
