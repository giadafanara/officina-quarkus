package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Proprietario;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Map;

@ApplicationScoped
public class ProprietarioRepository implements PanacheRepositoryBase<Proprietario, Integer> {

    public Proprietario findByEmail(String email) {
        String query= "select p from Proprietario p where lower(p.email) = :email";
        PanacheQuery<Proprietario> proprietario = find(query, Map.of("email", email.toLowerCase()));
        return proprietario.firstResult();
    }
}
