package it.itsincom.web;

import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.service.LavorazioneService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Path("/api/lavorazioni")
@Produces(MediaType.APPLICATION_JSON)
public class LavorazioneResource {

    private final LavorazioneService lavorazioneService;

    public LavorazioneResource(LavorazioneService lavorazioneService) {
        this.lavorazioneService = lavorazioneService;
    }

    @GET
    @Path("/presenti")
    public List<Lavorazione> getPresenti() {
        return lavorazioneService.getVeicoliPresenti();
    }

    @GET
    @Path("/storico/{targa}")
    public List<Lavorazione> getStorico(@PathParam("targa") String targa) {
        return lavorazioneService.getStoricoVeicolo(targa);
    }

    @GET
    @Path("/giorno/{data}")
    public List<Lavorazione> getPresentiIlGiorno(@PathParam("data") String data) {
        LocalDate giorno = LocalDate.parse(data);
        return lavorazioneService.getVeicoloPresentiIlGiorno(giorno);
    }
}
