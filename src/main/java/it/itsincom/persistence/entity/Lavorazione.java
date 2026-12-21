package it.itsincom.persistence.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Lavorazione")
public class Lavorazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "veicolo_id", nullable = false)
    private Veicolo veicolo;

    @Column(name = "stato", nullable = false, columnDefinition = "TEXT")
    private String stato;

    @Column(name = "data_ingresso", nullable = false)
    private LocalDate dataIngresso;

    @Column(name = "data_inizio_lavorazione")
    private LocalDate dataInizio;

    @Column(name = "data_fine_lavorazione")
    private LocalDate dataFine;

    @Column(name = "data_ritiro")
    private LocalDate dataRitiro;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    public Lavorazione() {
    }

    public Lavorazione(int id, Veicolo veicolo, String stato, LocalDate dataIngresso, LocalDate dataInizio, LocalDate dataFine, LocalDate dataRitiro, String note) {
        this.id = id;
        this.veicolo = veicolo;
        this.stato = stato;
        this.dataIngresso = dataIngresso;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.dataRitiro = dataRitiro;
        this.note = note;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Veicolo getVeicolo() {
        return veicolo;
    }

    public void setVeicolo(Veicolo veicolo) {
        this.veicolo = veicolo;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public void setDataIngresso(LocalDate dataIngresso) {
        this.dataIngresso = dataIngresso;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    public LocalDate getDataRitiro() {
        return dataRitiro;
    }

    public void setDataRitiro(LocalDate dataRitiro) {
        this.dataRitiro = dataRitiro;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
