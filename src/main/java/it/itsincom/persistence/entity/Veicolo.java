package it.itsincom.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "veicolo")
public class Veicolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "targa", nullable = false, unique = true, columnDefinition = "TEXT")
    private String targa;

    @Column(name = "modello", columnDefinition = "TEXT")
    private String modello;

    @ManyToOne(optional = false)
    @JoinColumn(name = "proprietario_id", nullable = false)
    private Proprietario proprietario;

    public Veicolo() {
    }

    public Veicolo(int id, String targa, String modello, Proprietario proprietario) {
        this.id = id;
        this.targa = targa;
        this.modello = modello;
        this.proprietario = proprietario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public void setProprietario(Proprietario proprietario) {
        this.proprietario = proprietario;
    }
}
