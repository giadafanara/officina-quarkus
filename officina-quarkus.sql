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

INSERT INTO proprietario (nome, cognome, telefono, email) VALUES
                                                              ('Mario',  'Rossi',   '333 1234567', 'mario.rossi@email.it'),
                                                              ('Giulia', 'Bianchi', '347 9876543', 'giulia.bianchi@email.it'),
                                                              ('Luca',   'Verdi',   '320 5554321', 'luca.verdi@email.it'),
                                                              ('Sara',   'Conti',   '349 1122334', 'sara.conti@email.it'),
                                                              ('Paolo',  'Neri',    NULL,          NULL);

INSERT INTO veicolo (targa, marca, modello, proprietario_id) VALUES
    ('AB123CD', 'Fiat',       'Panda', (SELECT id FROM proprietario WHERE email = 'mario.rossi@email.it' LIMIT 1)),
('CD456EF', 'Volkswagen', 'Golf',  (SELECT id FROM proprietario WHERE email = 'mario.rossi@email.it' LIMIT 1)),
('EF789GH', 'Toyota',     'Yaris', (SELECT id FROM proprietario WHERE email = 'giulia.bianchi@email.it' LIMIT 1)),
('GH012IJ', 'Ford',       'Focus', (SELECT id FROM proprietario WHERE email = 'luca.verdi@email.it' LIMIT 1)),
('IJ345KL', 'Renault',    'Clio',  (SELECT id FROM proprietario WHERE email = 'sara.conti@email.it' LIMIT 1)),
('KL678MN', NULL,         NULL,    (SELECT id FROM proprietario WHERE nome = 'Paolo' AND cognome = 'Neri' LIMIT 1));

INSERT INTO lavorazione (veicolo_id, stato, data_ingresso, data_inizio_lavorazione, data_fine_lavorazione, data_ritiro, note) VALUES
                                                                                                                                  ((SELECT id FROM veicolo WHERE targa = 'AB123CD'), 'RITIRATO',       '2026-11-10', '2026-11-11', '2026-11-13', '2026-11-14', 'Tagliando completo e cambio filtri'),
                                                                                                                                  ((SELECT id FROM veicolo WHERE targa = 'AB123CD'), 'IN LAVORAZIONE', '2026-12-20', '2026-12-21', NULL,         NULL,         'Sostituzione pastiglie freni anteriori'),
                                                                                                                                  ((SELECT id FROM veicolo WHERE targa = 'CD456EF'), 'ARRIVATO',       '2026-12-22', NULL,         NULL,         NULL,         'Rumore sospensione posteriore'),
                                                                                                                                  ((SELECT id FROM veicolo WHERE targa = 'EF789GH'), 'ACCETTATO',      '2026-12-21', NULL,         NULL,         NULL,         'Controllo frizione'),
                                                                                                                                  ((SELECT id FROM veicolo WHERE targa = 'GH012IJ'), 'PRONTO',         '2026-12-19', '2026-12-20', '2026-12-22', NULL,         'Cambio batteria e controllo alternatore'),
                                                                                                                                  ((SELECT id FROM veicolo WHERE targa = 'IJ345KL'), 'RITIRATO',       '2026-12-15', '2026-12-16', '2026-12-17', '2026-12-18', 'Revisione periodica'),
                                                                                                                                  ((SELECT id FROM veicolo WHERE targa = 'KL678MN'), 'ARRIVATO',       '2026-12-22', NULL,         NULL,         NULL,         NULL);