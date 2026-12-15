package it.itsincom.service;

import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.persistence.entity.Proprietario;
import it.itsincom.persistence.entity.Veicolo;
import it.itsincom.persistence.repository.LavorazioneRepository;
import it.itsincom.persistence.repository.ProprietarioRepository;
import it.itsincom.persistence.repository.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class LavorazioneService {

    private final ProprietarioRepository proprietarioRepository;
    private final VeicoloRepository veicoloRepository;
    private final LavorazioneRepository lavorazioneRepository;

    public LavorazioneService(ProprietarioRepository proprietarioRepository, VeicoloRepository veicoloRepository, LavorazioneRepository lavorazioneRepository) {
        this.proprietarioRepository = proprietarioRepository;
        this.veicoloRepository = veicoloRepository;
        this.lavorazioneRepository = lavorazioneRepository;
    }

    public List<Lavorazione> getVeicoliPresenti() {
        return lavorazioneRepository.findPresentiAlMomento();
    }

    public List<Lavorazione> getStoricoVeicolo(String targa) {
        return lavorazioneRepository.findStoricoByTarga(targa);
    }

    public List<Lavorazione> getVeicoloPresentiIlGiorno(LocalDate giorno) {
        return lavorazioneRepository.findPresentiIlGiorno(giorno);
    }

    @Transactional
    public Optional<Lavorazione> riceviNuovoVeicolo(String targa, String marca, String modello, String nomeProprietario, String cognomeProprietario, String telefono, String email, String note) {
        Lavorazione giaPresente = lavorazioneRepository.findApertaByTarga(targa);
        if (giaPresente != null) {
            return Optional.empty();
        }

        Proprietario proprietario = proprietarioRepository.findByEmail(email);
        if (proprietario == null) {
            proprietario = new Proprietario();
            proprietario.setNome(nomeProprietario);
            proprietario.setCognome(cognomeProprietario);
            proprietario.setTelefono(telefono);
            proprietario.setEmail(email);
            proprietarioRepository.persist(proprietario);
        }

        Veicolo veicolo = veicoloRepository.findByTarga(targa);
        if (veicolo == null) {
            veicolo = new Veicolo();
            veicolo.setTarga(targa.toUpperCase());
            veicolo.setMarca(marca);
            veicolo.setModello(modello);
            veicolo.setProprietario(proprietario);
            veicoloRepository.persist(veicolo);
        }

        Lavorazione lavorazione = new Lavorazione();
        lavorazione.setVeicolo(veicolo);
        lavorazione.setStato("ARRIVATO");
        lavorazione.setDataIngresso(LocalDate.now());
        lavorazione.setNote(note);
        lavorazioneRepository.persist(lavorazione);
        return Optional.of(lavorazione);
    }

}
