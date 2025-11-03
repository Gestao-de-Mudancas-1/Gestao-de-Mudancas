package model;

public class Resultado {
    private int id;
    private int mudancaId;
    private boolean sucesso;
    private String falhas;
    private String efeitosColaterais;
    private String recomendacoes;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMudancaId() { return mudancaId; }
    public void setMudancaId(int mudancaId) { this.mudancaId = mudancaId; }

    public boolean isSucesso() { return sucesso; }
    public void setSucesso(boolean sucesso) { this.sucesso = sucesso; }

    public String getFalhas() { return falhas; }
    public void setFalhas(String falhas) { this.falhas = falhas; }

    public String getEfeitosColaterais() { return efeitosColaterais; }
    public void setEfeitosColaterais(String efeitosColaterais) { this.efeitosColaterais = efeitosColaterais; }

    public String getRecomendacoes() { return recomendacoes; }
    public void setRecomendacoes(String recomendacoes) { this.recomendacoes = recomendacoes; }
}
