CREATE TABLE IF NOT EXISTS tb_contatos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    celular VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS tb_locais (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    endereco VARCHAR(150),
    nomeResponsavel VARCHAR(100),
    celularResponsavel VARCHAR(20),
    emailResponsavel VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS tb_compromissos (
    id SERIAL PRIMARY KEY,
    id_contato INT NOT NULL REFERENCES tb_contatos(id),
    id_local INT NOT NULL REFERENCES tb_locais(id),
    data_hora TIMESTAMP NOT NULL,
    observacao VARCHAR(255)
);
