package it.itsincom.web;

import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.service.LavorazioneService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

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

    @POST
    @Path("/ingresso")
    public Response riceviVeicolo(@QueryParam("targa") String targa,
                                  @QueryParam("marca") String marca,
                                  @QueryParam("modello") String modello,
                                  @QueryParam("nome") String nome,
                                  @QueryParam("cognome") String cognome,
                                  @QueryParam("telefono") String telefono,
                                  @QueryParam("email") String email,
                                  @QueryParam("note") String note) {
        Optional<Lavorazione> creata = lavorazioneService.riceviNuovoVeicolo(
                targa, marca, modello, nome, cognome, telefono, email, note
        );

        if (creata.isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Il veicolo è già presente in officina.")
                    .build();
        }

        return Response.status(Response.Status.CREATED).entity(creata.get()).build();
    }

    @PUT
    @Path("/{targa}/stato")
    public Response modificaStato(@PathParam("targa") String targa, @QueryParam("nuovoStato") String nuovoStato) {
        Optional<Lavorazione> aggiornata = lavorazioneService.aggiornaStatoVeicolo(targa, nuovoStato);

        if (aggiornata.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).entity("Veicolo non trovato in officina oppure passaggio di stato non valido.")
                    .build();
        }

        return Response.ok(aggiornata.get()).build();
    }

    @GET
    @Path("/presenti/excel")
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
                            .header("Content-Disposition", "attachment; filename=\"veicoli_presenti_.xlsx\"" )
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
