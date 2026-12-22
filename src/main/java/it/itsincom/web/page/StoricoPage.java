package it.itsincom.web.page;

import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.persistence.entity.Veicolo;
import it.itsincom.service.LavorazioneService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.util.List;


@Path("/storico")
public class StoricoPage {

    private final Template storicoTemplate;
    private final LavorazioneService lavorazioneService;

    public StoricoPage(@Location("storico.qute.html")Template storicoTemplate, LavorazioneService lavorazioneService) {
        this.storicoTemplate = storicoTemplate;
        this.lavorazioneService = lavorazioneService;
    }

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance showStorico(@QueryParam("targa") String targa) {
        if (targa == null || targa.isBlank()) {
            return storicoTemplate.instance().data("ricercaEffettuata", false)
                    .data("targa", "")
                    .data("veicolo", null)
                    .data("lavorazioni", List.of());
        }

        String targaPulita = targa.trim().toUpperCase();
        List<Lavorazione> lavorazioni = lavorazioneService.getStoricoVeicolo(targaPulita);

        Veicolo veicolo = null;
        if(!lavorazioni.isEmpty()) {
            veicolo = lavorazioni.get(0).getVeicolo();
        }

        return storicoTemplate.instance().data("ricercaEffettuata", true)
                .data("targa", targaPulita)
                .data("veicolo", veicolo)
                .data("lavorazioni", lavorazioni);
    }
}
