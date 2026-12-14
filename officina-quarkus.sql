DROP TABLE IF EXISTS lavorazione;
DROP TABLE IF EXISTS veicolo;
DROP TABLE IF EXISTS proprietario;

CREATE TABLE proprietario (
    id SERIAL PRIMARY KEY,
    nome TEXT NOT NULL,
    cognome TEXT NOT NULL,
    telefono TEXT,
    email TEXT
);

CREATE TABLE veicolo (
    id SERIAL PRIMARY KEY,
    targa TEXT NOT NULL UNIQUE,
    marca TEXT,
    modello TEXT,
    proprietario_id INT NOT NULL,
    CONSTRAINT fk_veicolo_proprietario FOREIGN KEY (proprietario_id) REFERENCES proprietario(id)
);

CREATE TABLE lavorazione (
    id SERIAL PRIMARY KEY,
    veicolo_id INT NOT NULL,
    stato TEXT NOT NULL,
    data_ingresso DATE NOT NULL,
    data_inizio_lavorazione DATE,
    data_fine_lavorazione DATE,
    data_ritiro DATE,
    note TEXT,
    CONSTRAINT fk_lavorazione_veicolo FOREIGN KEY (veicolo_id) REFERENCES veicolo(id)
);