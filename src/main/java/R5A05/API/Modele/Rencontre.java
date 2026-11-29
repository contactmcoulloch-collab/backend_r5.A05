package R5A05.API.Modele;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rencontre")
public class Rencontre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rencontre_id")
    @JsonProperty("rencontreId")
    private int rencontre_id;

    @Column(name = "date_heure")
    @JsonProperty("dateHeure")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Timestamp date_heure;

    @Column(name = "equipe_adverse")
    @JsonProperty("equipeAdverse")
    private String equipe_adverse;

    @Column(name = "adresse")
    @JsonProperty("adresse")
    private String adresse;

    @Column(name = "lieu")
    @JsonProperty("lieu")
    private String lieu;

    @Column(name = "resultat")
    @JsonProperty("resultat")
    private String resultat;

    public int getRencontre_id() {
        return rencontre_id;
    }

    public void setRencontre_id(int rencontre_id) {
        this.rencontre_id = rencontre_id;
    }

    public Timestamp getDate_heure() {
        return date_heure;
    }

    public void setDate_heure(Timestamp date_heure) {
        this.date_heure = date_heure;
    }

    public String getEquipe_adverse() {
        return equipe_adverse;
    }

    public void setEquipe_adverse(String equipe_adverse) {
        this.equipe_adverse = equipe_adverse;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public String getResultat() {
        return resultat;
    }

    public void setResultat(String resultat) {
        this.resultat = resultat;
    }
}