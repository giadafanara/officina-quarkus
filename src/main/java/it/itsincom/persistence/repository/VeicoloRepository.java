package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Veicolo;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Map;

@ApplicationScoped
public class VeicoloRepository implements PanacheRepositoryBase<Veicolo,  Integer> {

    public Veicolo findByTarga(String targa) {
        String query = "select v from Veicolo v where upper(v.targa) = :targa";
        PanacheQuery<Veicolo> veicolo = find(query, Map.of("targa", targa.toUpperCase()));
        return veicolo.firstResult();
    }
}
