-- =====================================================================
-- MyBar - Script de criação do banco de dados 
-- =====================================================================

-- DROP DATABASE IF EXISTS banco_mybar;

CREATE DATABASE IF NOT EXISTS banco_mybar;
USE banco_mybar;

-- ---------------------------------------------------------------------
-- 1) usuario  (garçom, administrador, cozinha, atendente de balcão)
--    codigo é digitado pelo administrador (4 dígitos), não é auto incremento
-- ---------------------------------------------------------------------
CREATE TABLE usuario (
    codigo  INT          NOT NULL,
    nome    VARCHAR(255) NOT NULL,
    email   VARCHAR(125) NOT NULL,
    senha   TEXT         NOT NULL,
    tipo    VARCHAR(125) NOT NULL,
    ativo   BOOLEAN      NOT NULL DEFAULT TRUE,
    PRIMARY KEY (codigo)
);

-- ---------------------------------------------------------------------
-- 2) cliente 
-- ---------------------------------------------------------------------
CREATE TABLE cliente (
    cpf      VARCHAR(11)  NOT NULL,
    nome     VARCHAR(255) NOT NULL,
    celular  VARCHAR(15)  NOT NULL,
    sexo     VARCHAR(10)  NOT NULL,
    PRIMARY KEY (cpf)
);

-- ---------------------------------------------------------------------
-- 3) tipo_item  (Bebida, Comida, Sobremesa...)
--    gorjeta guardada como fração: 0.100 = 10%
-- ---------------------------------------------------------------------
CREATE TABLE tipo_item (
    codigo     INT           NOT NULL,
    descricao  VARCHAR(255)  NOT NULL,
    gorjeta    DECIMAL(4,3)  NOT NULL,
    cozinha    BOOLEAN       NOT NULL,
    ativo      BOOLEAN       NOT NULL DEFAULT TRUE,
    PRIMARY KEY (codigo)
);

-- ---------------------------------------------------------------------
-- 4) item_cardapio
-- ---------------------------------------------------------------------
CREATE TABLE item_cardapio (
    codigo            INT           NOT NULL,
    descricao         VARCHAR(255)  NOT NULL,
    valor             DECIMAL(8,2)  NOT NULL,
    tipo_item_codigo  INT           NOT NULL,
    ativo             BOOLEAN       NOT NULL DEFAULT TRUE,
    PRIMARY KEY (codigo),
    CONSTRAINT fk_item_tipo
        FOREIGN KEY (tipo_item_codigo) REFERENCES tipo_item (codigo)
);

-- ---------------------------------------------------------------------
-- 5) conta  (ativo = conta aberta)
-- ---------------------------------------------------------------------
CREATE TABLE conta (
    id             INT         NOT NULL AUTO_INCREMENT,
    numero         INT         NOT NULL,
    ativo          BOOLEAN     NOT NULL DEFAULT TRUE,
    data_abertura  DATE        NOT NULL,
    hora_abertura  TIME        NOT NULL,
    cliente_cpf    VARCHAR(11) NOT NULL,
    codigo_garcom  INT         NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_conta_cliente
        FOREIGN KEY (cliente_cpf)   REFERENCES cliente (cpf),
    CONSTRAINT fk_conta_garcom
        FOREIGN KEY (codigo_garcom) REFERENCES usuario (codigo)
);

-- ---------------------------------------------------------------------
-- 6) itens_conta
--    Colunas de remoção, cozinha e bar ficam NULL até o evento acontecer
--    (item recém lançado ainda não foi removido, recebido nem entregue)
-- ---------------------------------------------------------------------
CREATE TABLE itens_conta (
    id                        INT      NOT NULL AUTO_INCREMENT,
    conta_id                  INT      NOT NULL,
    item_cardapio_codigo      INT      NOT NULL,
    quantidade                INT      NOT NULL,
    ativo                     BOOLEAN  NOT NULL DEFAULT TRUE,
    garcom_lancamento         INT      NOT NULL,
    garcom_remocao            INT      NULL,
    data_solicitacao          DATE     NOT NULL,
    hora_solicitacao          TIME     NOT NULL,
    data_recebimento_cozinha  DATE     NULL,
    hora_recebimento_cozinha  TIME     NULL,
    data_entrega_cozinha      DATE     NULL,
    hora_entrega_cozinha      TIME     NULL,
    data_recebimento_bar      DATE     NULL,
    hora_recebimento_bar      TIME     NULL,
    data_entrega_bar          DATE     NULL,
    hora_entrega_bar          TIME     NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_itens_conta
        FOREIGN KEY (conta_id)             REFERENCES conta (id),
    CONSTRAINT fk_itens_item
        FOREIGN KEY (item_cardapio_codigo) REFERENCES item_cardapio (codigo),
    CONSTRAINT fk_itens_garcom_lanc
        FOREIGN KEY (garcom_lancamento)    REFERENCES usuario (codigo),
    CONSTRAINT fk_itens_garcom_rem
        FOREIGN KEY (garcom_remocao)       REFERENCES usuario (codigo)
);

-- ---------------------------------------------------------------------
-- 7) pagamentos
--    garcom_exclusao fica NULL enquanto o pagamento não for excluído
-- ---------------------------------------------------------------------
CREATE TABLE pagamentos (
    id                 INT           NOT NULL AUTO_INCREMENT,
    conta_id           INT           NOT NULL,
    valor              DECIMAL(8,2)  NOT NULL,
    forma_pagamento    VARCHAR(20)   NOT NULL,
    ativo              BOOLEAN       NOT NULL DEFAULT TRUE,
    garcom_lancamento  INT           NOT NULL,
    garcom_exclusao    INT           NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_pag_conta
        FOREIGN KEY (conta_id)          REFERENCES conta (id),
    CONSTRAINT fk_pag_garcom_lanc
        FOREIGN KEY (garcom_lancamento) REFERENCES usuario (codigo),
    CONSTRAINT fk_pag_garcom_excl
        FOREIGN KEY (garcom_exclusao)   REFERENCES usuario (codigo)
);

-- ---------------------------------------------------------------------
-- 8) configuracao  (na prática uma linha só: use sempre a de id = 1)
-- ---------------------------------------------------------------------
CREATE TABLE configuracao (
    id                    INT           NOT NULL AUTO_INCREMENT,
    valor_ingresso_masc   DECIMAL(8,2)  NOT NULL,
    valor_ingresso_femin  DECIMAL(8,2)  NOT NULL,
    modo_operacao         VARCHAR(50)   NOT NULL,
    `data`                DATE          NOT NULL,
    hora                  TIME          NOT NULL,
    PRIMARY KEY (id)
);
