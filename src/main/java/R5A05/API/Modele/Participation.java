package R5A05.API.Modele;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity // This tells Hibernate to make a table out of this class
@Table (name = "participation")
public class Participation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("participationId")
    @Column(name = "participation_id")
    private Integer participation_id;

    @JsonProperty("joueurId")
    @Column(name = "joueur_id")
    private int joueur_id;

    @JsonProperty("rencontreId")
    @Column(name = "rencontre_id")
    private int rencontre_id;

    @JsonProperty("titulaireOuRemplacant")
    @Column(name = "titulaire_ou_remplacant")
    private String titulaire_ou_remplacant;

    @Column(name = "poste")
    private String poste;

    @Column(name = "note_performance")
    @JsonProperty("note_performance")
    private Integer note_performance;

    // Objets imbriqués renvoyés au front (lecture seule, pas de colonne supplémentaire)
    @ManyToOne
    @JoinColumn(name = "joueur_id", insertable = false, updatable = false)
    @JsonProperty(value = "joueur", access = JsonProperty.Access.READ_ONLY)
    private Joueur joueur;

    @ManyToOne
    @JoinColumn(name = "rencontre_id", insertable = false, updatable = false)
    @JsonProperty(value = "rencontre", access = JsonProperty.Access.READ_ONLY)
    private Rencontre rencontre;

    public Integer getParticipation_id() {
      return participation_id;
    }

    public void setParticipation_id(Integer participation_id) {
      this.participation_id = participation_id;
    }

    public int getJoueur_id() {
      return joueur_id;
    }

    public void setJoueur_id(int joueur_id) {
      this.joueur_id = joueur_id;
    }

    public int getRencontre_id() {
      return rencontre_id;
    }

    public void setRencontre_id(int rencontre_id) {
      this.rencontre_id = rencontre_id;
    }

    public String getTitulaire_ou_remplacant() {
      return titulaire_ou_remplacant;
    }

    public void setTitulaire_ou_remplacant(String titulaire_ou_remplacant) {
      this.titulaire_ou_remplacant = titulaire_ou_remplacant;
    }

    public String getPoste() {
      return poste;
    }

    public void setPoste(String poste) {
      this.poste = poste;
    }

    public Integer getNote_performance() {
      return note_performance;
    }

    public void setNote_performance(Integer note_performance) {
      this.note_performance = note_performance;
    }

    public Joueur getJoueur() {
      return joueur;
    }

    public Rencontre getRencontre() {
      return rencontre;
    }

    // JSON "performance" renvoyé au front : entier 1 à 5, absent si pas encore évalué
    @JsonProperty("performance")
    public Integer getPerformance() {
      return (note_performance != null && note_performance > 0) ? note_performance : null;
    }

    // JSON "performance" reçu du front : nom de l'énumération PHP (ex. "BONNE")
    @JsonSetter("performance")
    public void setPerformance(String performance) {
      if (performance == null || performance.isBlank()) {
        this.note_performance = 0;
        return;
      }
      switch (performance) {
        case "EXCELLENTE":
          this.note_performance = 5;
          break;
        case "BONNE":
           this.note_performance = 4;
           break;
        case "MOYENNE":
          this.note_performance = 3;
          break;
        case "MAUVAISE":
          this.note_performance = 2;
          break;
        case "CATASTROPHIQUE":
          this.note_performance = 1;
          break;
        default:
          throw new IllegalArgumentException("Performance inconnue : " + performance);
      }
    }
}