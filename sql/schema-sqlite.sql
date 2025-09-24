-- SQLite schema
DROP TABLE IF EXISTS apontamento_consumo;
DROP TABLE IF EXISTS estoque;
DROP TABLE IF EXISTS unidade;
DROP TABLE IF EXISTS item;

CREATE TABLE item (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  nome TEXT NOT NULL,
  categoria TEXT,
  unidade_medida TEXT NOT NULL,
  estoque_minimo_global INTEGER NOT NULL
);

CREATE TABLE unidade (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  nome TEXT NOT NULL,
  sigla TEXT
);

CREATE TABLE estoque (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  unidade_id INTEGER NOT NULL REFERENCES unidade(id),
  item_id INTEGER NOT NULL REFERENCES item(id),
  quantidade_atual INTEGER NOT NULL,
  quantidade_ideal INTEGER NOT NULL,
  UNIQUE(unidade_id, item_id)
);

CREATE TABLE apontamento_consumo (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  unidade_id INTEGER NOT NULL REFERENCES unidade(id),
  item_id INTEGER NOT NULL REFERENCES item(id),
  quantidade INTEGER NOT NULL,
  data_hora TIMESTAMP NOT NULL,
  responsavel TEXT NOT NULL
);

-- seeds
INSERT INTO item (nome, categoria, unidade_medida, estoque_minimo_global) VALUES
 ('Tubo EDTA', 'Reagente', 'un', 50),
 ('Swab estéril', 'Descartável', 'un', 100);

INSERT INTO unidade (nome, sigla) VALUES ('Hematologia','HEM'), ('Imagem','IMG');

INSERT INTO estoque (unidade_id, item_id, quantidade_atual, quantidade_ideal) VALUES
 (1, 1, 120, 150),
 (1, 2, 80, 120),
 (2, 1, 60, 120),
 (2, 2, 110, 140);
