package it.itsincom.web.page;

import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.service.LavorazioneService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.Optional;

@Path("/ingresso")
public class IngressoPage {

    private final Template ingressoTemplate;
    private final LavorazioneService lavorazioneService;

    public IngressoPage(@Location("ingresso.qute.html") Template ingressoTemplate, LavorazioneService lavorazioneService) {
        this.ingressoTemplate = ingressoTemplate;
        this.lavorazioneService = lavorazioneService;
    }

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance showForm() {
        return ingressoTemplate.instance()
                .data("errorMessage", null)
                .data("successMessage", null);
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance salvaIngresso(@FormParam("targa") String targa,
                                          @FormParam("marca") String marca,
                                          @FormParam("modello") String modello,
                                          @FormParam("nome") String nome,
                                          @FormParam("cognome") String cognome,
                                          @FormParam("telefono") String telefono,
                                          @FormParam("email") String email,
                                          @FormParam("note") String note) {

        if (targa == null || targa.isBlank()
                || nome == null || nome.isBlank()
                || cognome == null ||  cognome.isBlank()
                || email == null || email.isBlank()) {
            return ingressoTemplate.instance()
                    .data("errorMessage", "Compila tutti i campi obbligatori (targa, nome, cognome, email).")
                    .data("successMessage", null);
        }

        String targaPulita = targa.trim().toUpperCase();
        String emailPulita = email.trim().toLowerCase();

        String marcaPulita = null;
        if (marca != null) {
            marcaPulita = marca.trim();
        }

        String modelloPulito = null;
        if (modello != null) {
            modelloPulito = modello.trim();
        }

        String telefonoPulito = null;
        if (telefono != null) {
            telefonoPulito = telefono.trim();
        }

        String notePulite = null;
        if (note != null) {
            notePulite = note.trim();
        }

        Optional<Lavorazione> creata = lavorazioneService.riceviNuovoVeicolo(
                targaPulita,
                marcaPulita,
                modelloPulito,
                nome.trim(),
                cognome.trim(),
                telefonoPulito,
                emailPulita,
                notePulite
        );

        if (creata.isEmpty()) {
            return ingressoTemplate.instance()
                    .data("errorMessage", "Il veicolo " + targaPulita + " è già presente in officina.")
                    .data("successMessage", null);
        }

        return ingressoTemplate.instance()
                .data("errorMessage", null)
                .data("successMessage", "Veicolo " + targaPulita + " registrato correttamente con stato ARRIVATO.");
    }
}
