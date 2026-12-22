package it.itsincom.web.page;

import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.service.LavorazioneService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@Path("/giorno")
public class GiornoPage {

    private final Template giornoTemplate;
    private final LavorazioneService lavorazioneService;

    public GiornoPage(@Location("giorno.qute.html")Template giornoTemplate, LavorazioneService lavorazioneService) {
        this.giornoTemplate = giornoTemplate;
        this.lavorazioneService = lavorazioneService;
    }

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance showGiorno(@QueryParam("data") String data){
        LocalDate giorno;
        if(data == null || data.isBlank()) {
            giorno = LocalDate.now();
        } else {
            try{
                giorno = LocalDate.parse(data.trim());
            } catch (DateTimeParseException e){
                return giornoTemplate.instance().data("dataSelezionata", data)
                        .data("lavorazioni", List.of())
                        .data("totale", 0)
                        .data("errorMessage", "Formato data non valido. Usa il formato AAAA-MM-GG.");
            }
        }

        List<Lavorazione> lavorazioni = lavorazioneService.getVeicoloPresentiIlGiorno(giorno);

        return giornoTemplate.instance().data("dataSelezionata", giorno.toString())
                .data("lavorazioni", lavorazioni)
                .data("totale", lavorazioni.size())
                .data("errorMessage", null);
    }
}
