package it.itsincom.web.page;

import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.service.LavorazioneService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@Path("/")
public class HomePage {

    private final Template homeTemplate;
    private final LavorazioneService lavorazioneService;

    public HomePage(@Location("home.qute.html") Template homeTemplate, LavorazioneService lavorazioneService) {
        this.homeTemplate = homeTemplate;
        this.lavorazioneService = lavorazioneService;
    }

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance showHome(@QueryParam("esito") String esito) {
        List<Lavorazione> presenti = lavorazioneService.getVeicoliPresenti();

        int arrivati = 0;
        int accettati = 0;
        int inLavorazione = 0;
        int pronti = 0;

        for (Lavorazione l : presenti) {
            if ("ARRIVATO".equals(l.getStato())) {
                arrivati++;
            } else if ("ACCETTATO".equals(l.getStato())) {
                accettati++;
            } else if ("IN LAVORAZIONE".equals(l.getStato())) {
                inLavorazione++;
            } else if ("PRONTO".equals(l.getStato())) {
                pronti++;
            }
        }

        return homeTemplate.instance()
                .data("presenti", presenti)
                .data("totalePresenti", presenti.size())
                .data("arrivati", arrivati)
                .data("accettati", accettati)
                .data("inLavorazione", inLavorazione)
                .data("pronti", pronti)
                .data("esito", esito);
    }

    @POST
    @Path("/stato")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response aggiornaStato(@FormParam("targa") String targa, @FormParam("nuovoStato") String nuovoStato) {

        if (targa == null || targa.isBlank() || nuovoStato == null || nuovoStato.isBlank()) {
            return Response.seeOther(URI.create("?esito=stato_err")).build();
        }

        Optional<Lavorazione> aggiornata = lavorazioneService.aggiornaStatoVeicolo(
                targa.trim().toUpperCase(),
                nuovoStato
        );

        String esito = "stato_err";
        if (aggiornata.isPresent()) {
            esito = "stato_ok";
        }

        return Response.seeOther(URI.create("/?esito=" + esito)).build();
    }

    @GET
    @Path("/excel")
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response esportaVeicoliPresenti() {
        File tempFile = null;
        try {
            tempFile = File.createTempFile("veicoli_presenti_", ".xlsx");
            tempFile.deleteOnExit();

            List<Lavorazione> presenti = lavorazioneService.getVeicoliPresenti();

            if (presenti != null && !presenti.isEmpty()) {
                lavorazioneService.exportPresentiToExcel(presenti, tempFile.getPath());

                if (tempFile.exists() && tempFile.length() > 0) {
                    return Response.ok(tempFile)
                            .header("Content-Disposition", "attachment; filename=\"veicoli_presenti.xlsx\"")
                            .build();
                }
            }

            if (tempFile.exists()) {
                tempFile.delete();
            }
            return Response.status(Response.Status.NO_CONTENT).build();

        } catch (IOException e) {
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
            return Response.serverError().build();
        }
    }
}
