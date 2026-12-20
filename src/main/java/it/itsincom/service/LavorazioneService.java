package it.itsincom.service;

import it.itsincom.persistence.entity.Lavorazione;
import it.itsincom.persistence.entity.Proprietario;
import it.itsincom.persistence.entity.Veicolo;
import it.itsincom.persistence.repository.LavorazioneRepository;
import it.itsincom.persistence.repository.ProprietarioRepository;
import it.itsincom.persistence.repository.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.apache.poi.ss.usermodel.TableStyleType.headerRow;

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

    @Transactional
    public Optional<Lavorazione> riceviNuovoVeicolo(String targa, String marca, String modello, String nomeProprietario, String cognomeProprietario, String telefono, String email, String note) {
        Lavorazione giaPresente = lavorazioneRepository.findApertaByTarga(targa);
        if (giaPresente != null) {
            return Optional.empty();
        }

        Proprietario proprietario = proprietarioRepository.findByEmail(email);
        if (proprietario == null) {
            proprietario = new Proprietario();
            proprietario.setNome(nomeProprietario);
            proprietario.setCognome(cognomeProprietario);
            proprietario.setTelefono(telefono);
            proprietario.setEmail(email);
            proprietarioRepository.persist(proprietario);
        }

        Veicolo veicolo = veicoloRepository.findByTarga(targa);
        if (veicolo == null) {
            veicolo = new Veicolo();
            veicolo.setTarga(targa.toUpperCase());
            veicolo.setMarca(marca);
            veicolo.setModello(modello);
            veicolo.setProprietario(proprietario);
            veicoloRepository.persist(veicolo);
        }

        Lavorazione lavorazione = new Lavorazione();
        lavorazione.setVeicolo(veicolo);
        lavorazione.setStato("ARRIVATO");
        lavorazione.setDataIngresso(LocalDate.now());
        lavorazione.setNote(note);
        lavorazioneRepository.persist(lavorazione);
        return Optional.of(lavorazione);
    }

    @Transactional
    public Optional<Lavorazione> aggiornaStatoVeicolo(String targa, String nuovoStato){
        Lavorazione lavorazione = lavorazioneRepository.findApertaByTarga(targa);

        if (lavorazione == null) {
            return Optional.empty();
        }

        String statoPulito = nuovoStato.toUpperCase().trim();
        String statoAttuale = lavorazione.getStato();

        if (statoAttuale.equals("ARRIVATO") && statoPulito.equals("ACCETTATO")) {
            lavorazione.setStato("ACCETTATO");
        } else if (statoAttuale.equals("ACCETTATO") && statoPulito.equals("IN LAVORAZIONE")) {
            lavorazione.setStato("IN LAVORAZIONE");
            lavorazione.setDataInizio(LocalDate.now());
        } else if (statoAttuale.equals("IN LAVORAZIONE") && statoPulito.equals("PRONTO")) {
            lavorazione.setStato("PRONTO");
            lavorazione.setDataFine(LocalDate.now());
        } else if (statoAttuale.equals("PRONTO") && statoPulito.equals("RITIRATO")) {
            lavorazione.setStato("RITIRATO");
            lavorazione.setDataRitiro(LocalDate.now());
        } else {
            return Optional.empty();
        }

        return Optional.of(lavorazione);
    }

    public void exportPresentiToExcel(List<Lavorazione> presenti, String path) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Veicoli Presenti");

            Row headerRow = sheet.createRow(0);
            String[] header = {
                    "TARGA",
                    "MARCA",
                    "MODELLO",
                    "PROPRIETARIO",
                    "TELEFONO",
                    "EMAIL",
                    "STATO",
                    "DATA INGRESSO",
                    "DATA INIZIO LAVORAZIONE",
                    "DATA FINE LAVORAZIONE",
                    "NOTE"
            };

            for (int i = 0; i < header.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(header[i]);
            }

            int rowNum = 1;
            for (Lavorazione l : presenti) {
                Row row = sheet.createRow(rowNum);
                rowNum++;

                String marca = "";
                if (l.getVeicolo().getMarca() != null) {
                    marca = l.getVeicolo().getMarca();
                }

                String modello = "";
                if (l.getVeicolo().getModello() != null) {
                    modello = l.getVeicolo().getModello();
                }

                String nome = "";
                if (l.getVeicolo().getProprietario().getNome() != null) {
                    nome = l.getVeicolo().getProprietario().getNome();
                }

                String cognome = "";
                if (l.getVeicolo().getProprietario().getCognome() != null) {
                    cognome = l.getVeicolo().getProprietario().getCognome();
                }

                String proprietario = nome  + " " + cognome;

                String telefono = "";
                if (l.getVeicolo().getProprietario().getTelefono() != null) {
                    telefono = l.getVeicolo().getProprietario().getTelefono();
                }

                String email = "";
                if (l.getVeicolo().getProprietario().getEmail() != null) {
                    email = l.getVeicolo().getProprietario().getEmail();
                }

                String dataInizio = "";
                if (l.getDataInizio() != null) {
                    dataInizio = l.getDataInizio().toString();
                }

                String dataFine = "";
                if (l.getDataFine() != null) {
                    dataFine = l.getDataFine().toString();
                }

                String note = "";
                if (l.getNote() != null) {
                    note = l.getNote();
                }

                row.createCell(0).setCellValue(l.getVeicolo().getTarga());
                row.createCell(1).setCellValue(marca);
                row.createCell(2).setCellValue(modello);
                row.createCell(3).setCellValue(proprietario);
                row.createCell(4).setCellValue(telefono);
                row.createCell(5).setCellValue(email);
                row.createCell(6).setCellValue(l.getStato());
                row.createCell(7).setCellValue(l.getDataIngresso().toString());
                row.createCell(8).setCellValue(dataInizio);
                row.createCell(9).setCellValue(dataFine);
                row.createCell(10).setCellValue(note);
            }

            try (FileOutputStream fileOut = new FileOutputStream(path)) {
                workbook.write(fileOut);
            }
        }
    }

}
