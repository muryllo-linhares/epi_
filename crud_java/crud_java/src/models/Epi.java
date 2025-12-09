package models;

import java.util.Date;

public class Epi {
    private int id_epi;
    private String nm_epi;
    private int ca;
    private Date validade_epi;
    private int quantidade;

    // Construtores
    public Epi() {
    }
    
    public Epi(String nm_epi, int ca, Date validade_epi, int quantidade) {
        this.nm_epi = nm_epi;
        this.ca = ca;
        this.validade_epi = validade_epi;
        this.quantidade = quantidade;
    }

    public Epi(int id_epi, String nm_epi, int ca, Date validade_epi, int quantidade) {
        this.id_epi = id_epi;
        this.nm_epi = nm_epi;
        this.ca = ca;
        this.validade_epi = validade_epi;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public int getId_epi() {
        return id_epi;
    }
    
    public void setId_epi(int id_epi) {
        this.id_epi = id_epi;
    }

    public String getNm_epi() {
        return nm_epi;
    }

    public void setNm_epi(String nm_epi) {
        this.nm_epi = nm_epi;
    }

    public int getCa() {
        return ca;
    }

    public void setCa(int ca) {
        this.ca = ca;
    }

    public Date getValidade_epi() {
        return validade_epi;
    }

    public void setValidade_epi(Date validade_epi) {
        this.validade_epi = validade_epi;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    @Override
    public String toString() {
        return "Epi [id_epi=" + id_epi + ", nm_epi=" + nm_epi + ", ca=" + ca + 
               ", validade_epi=" + validade_epi + ", quantidade=" + quantidade + "]";
    }
}