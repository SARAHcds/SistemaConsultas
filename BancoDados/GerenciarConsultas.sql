DROP DATABASE IF EXISTS db_consultas;

CREATE DATABASE db_consultas;

USE db_consultas;

CREATE TABLE Cliente (
                         id INT PRIMARY KEY AUTO_INCREMENT,
                         nome VARCHAR(150) NOT NULL,
                         cpf VARCHAR(11) NOT NULL UNIQUE,
                         email VARCHAR(150) NOT NULL,
                         telefone VARCHAR(11) NOT NULL,
                         nascimento DATE NOT NULL
);

CREATE TABLE Medico (
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        nome VARCHAR(150) NOT NULL,
                        cpf VARCHAR(11) NOT NULL UNIQUE,
                        senha VARCHAR(8) NOT NULL,
                        telefone VARCHAR(11) NOT NULL,
                        especialidade VARCHAR(30),
                        status VARCHAR(15) DEFAULT 'ATIVO'
);

CREATE TABLE Colaborador (
                             id INT PRIMARY KEY AUTO_INCREMENT,
                             nome VARCHAR(150) NOT NULL,
                             cpf VARCHAR(11) NOT NULL UNIQUE,
                             senha VARCHAR(8) NOT NULL
);

CREATE TABLE Consulta (
                          protocolo BIGINT PRIMARY KEY AUTO_INCREMENT,
                          data_consulta DATE NOT NULL,
                          hora_consulta TIME NOT NULL,
                          status VARCHAR(15),
                          id_cliente INT,
                          id_medico INT,
                          FOREIGN KEY (id_cliente) REFERENCES Cliente(id),
                          FOREIGN KEY (id_medico) REFERENCES Medico(id)
);

INSERT INTO Colaborador (nome, cpf, senha)
VALUES ('Colaborador Teste', '12345678901', '12345678');

INSERT INTO Medico (nome, cpf, senha, telefone, especialidade, status) VALUES
                                                                           ('Dr. Carlos Henrique', '00000000000', '12345678', '11988887777', 'Clínico Geral','ATIVO'),
                                                                           ('Dra. Mariana Lopes', '10233344455', '12345678', '11977776666', 'Cardiologia', 'ATIVO'),
                                                                           ('Dr. Rafael Mendes', '10344455566', '12345678', '11966665555', 'Dermatologia', 'ATIVO'),
                                                                           ('Dra. Camila Rocha', '10455566677','12345678', '11955554444', 'Pediatria','ATIVO'),
                                                                           ('Dr. Bruno Almeida', '10566677788','12345678', '11944443333', 'Ortopedia','ATIVO'),
                                                                           ('Dra. Ana Paula', '10111111111','12345678', '11999999999', 'Dermatologia', 'ATIVO'),
                                                                           ('Dr. Carlos Lima', '10222222222','12345678', '11988888888', 'Cardiologia', 'ATIVO');

SELECT * FROM Cons
                  ulta;
SELECT * FROM Medico;