package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Lavorazione;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Map;

@ApplicationScoped
public class LavorazioneRepository implements PanacheRepositoryBase<Lavorazione, Integer> {

    public List<Lavorazione> findPresentiAlMomento() {
        String query = "select l from Lavorazione l where l.stato != 'RITIRATO' and l.dataRitiro is null";
        PanacheQuery<Lavorazione> lavorazioni = find(query);
        return lavorazioni.list();
    }

    public List<Lavorazione> findStoricoByTarga(String targa) {
        String query = "select l from Lavorazione l where upper(l.veicolo.targa) = :targa order by l.dataIngresso desc";
        PanacheQuery<Lavorazione> lavorazioni = find(query, Map.of("targa", targa.toUpperCase()));
        return lavorazioni.list();
    }
}
