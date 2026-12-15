package it.itsincom.service;

import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.persistence.repository.LavorazioneRepository;
import it.itsincom.persistence.repository.ProprietarioRepository;
import it.itsincom.persistence.repository.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.List;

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
}
