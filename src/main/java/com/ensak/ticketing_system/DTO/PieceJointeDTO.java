package com.ensak.ticketing_system.DTO;


public class PieceJointeDTO {


    private Long pjId;
    private String nomStocke;
    private String nomOriginal;
    private String typeFichier;
    private Long taille;
    private String url;

    public Long getPjId() {
        return pjId;
    }

    public void setPjId(Long pjId) {
        this.pjId = pjId;
    }

    public String getNomStocke() {
        return nomStocke;
    }

    public void setNomStocke(String nomStocke) {
        this.nomStocke = nomStocke;
    }

    public String getNomOriginal() {
        return nomOriginal;
    }
    public void setNomOriginal(String nomOriginal) {this.nomOriginal = nomOriginal;}

    public String getTypeFichier() {
        return typeFichier;
    }

    public void setTypeFichier(String typeFichier) {
        this.typeFichier = typeFichier;
    }

    public Long getTaille() {
        return taille;
    }

    public void setTaille(Long taille) {
        this.taille = taille;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
