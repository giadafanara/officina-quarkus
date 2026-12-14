package it.itsincom.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "proprietario")
public class Proprietario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nome", nullable = false, columnDefinition = "TEXT")
    private String nome;

    @Column(name = "cognome", nullable = false, columnDefinition = "TEXT")
    private String cognome;

    @Column(name = "telefono", columnDefinition = "TEXT")
    private String telefono;

    @Column(name = "email", columnDefinition = "TEXT")
    private String email;

    public Proprietario() {
    }

    public Proprietario(String nome, int id, String cognome, String telefono, String email) {
        this.nome = nome;
        this.id = id;
        this.cognome = cognome;
        this.telefono = telefono;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
