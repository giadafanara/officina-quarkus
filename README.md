# Officina Meccanica (officina-quarkus)

Questo progetto è una semplice web app per gestire un'officina meccanica, realizzata con Java, Quarkus, Qute e PostgreSQL.
Permette di registrare i veicoli che arrivano in officina, aggiornare lo stato della lavorazione, controllare lo storico tramite targa, vedere quali veicoli erano presenti in una certa data e scaricare un file Excel con i veicoli ancora in officina.

## Cosa si può fare

* Vedere l'elenco dei **veicoli presenti** in officina e quanti ce ne sono per ogni stato.
* **Aggiornare lo stato** di un veicolo direttamente dalla tabella con un pulsante.
* **Registrare un nuovo ingresso** inserendo i dati del veicolo e del proprietario (se la targa o l'email esistono già nel database, vengono riutilizzati senza creare duplicati).
* Cercare lo **storico di una targa** per vedere tutte le lavorazioni passate e in corso.
* Filtrare i veicoli **presenti in un giorno specifico**.
* **Esportare in Excel** (`.xlsx`) la lista dei veicoli attualmente presenti in officina.

### Stati della lavorazione

Ogni veicolo segue questo percorso:

`ARRIVATO` → `ACCETTATO` → `IN LAVORAZIONE` → `PRONTO` → `RITIRATO`

Quando un veicolo entra viene salvato come `ARRIVATO` con la data di ingresso. Man mano che cambia stato si aggiornano da sole le date (inizio lavori, fine lavori e ritiro). Quando diventa `RITIRATO` non compare più nella pagina dei presenti, ma resta visibile nello storico.

## Configurazione e avvio del progetto

### 1. Database
Creare un database PostgreSQL vuoto ed eseguire lo script `officina-quarkus.sql` che si trova nella cartella principale del progetto.
Lo script crea le tre tabelle (`proprietario`, `veicolo`, `lavorazione`) e inserisce già alcuni dati di esempio per provare subito l'applicazione.

### 2. Configurazione del progetto
Per collegare l'applicazione al proprio database, controllare e aggiornare il file `src/main/resources/application.properties` con le proprie credenziali. Esempio:

```properties
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=TUO_NOME
quarkus.datasource.password=TUA_PASSWORD
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/TUO_DATABASE
```

### 3. Avvio del progetto
Per avviare il progetto basta aprire IntelliJ, aprire la cartella `officina-quarkus`, aspettare che finisca di caricare e cliccare sul tasto **Run**.
Una volta avviato, il sito sarà raggiungibile nel browser all'indirizzo: `http://localhost:8080`.

## Pagine principali

* `/` — Homepage con i veicoli attualmente presenti e il cambio stato
* `/ingresso` — Form per registrare un nuovo veicolo
* `/storico` — Ricerca dello storico lavorazioni tramite targa
* `/giorno` — Elenco dei veicoli presenti in una determinata data

## Endpoint API

Oltre alle pagine HTML, il backend espone anche questi endpoint REST sotto `/api/lavorazioni`:

* `GET /api/lavorazioni/presenti` — lista dei veicoli presenti in formato JSON
* `GET /api/lavorazioni/storico/{targa}` — storico lavorazioni della targa scelta
* `GET /api/lavorazioni/giorno/{data}` — veicoli presenti nella data indicata (`AAAA-MM-GG`)
* `POST /api/lavorazioni/ingresso` — registra un nuovo ingresso (parametri query)
* `PUT /api/lavorazioni/{targa}/stato` — aggiorna lo stato di un veicolo (`nuovoStato` come parametro query)
* `GET /api/lavorazioni/presenti/excel` — scarica il file `veicoli_presenti.xlsx` con i veicoli presenti