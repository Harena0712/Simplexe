DROP DATABASE IF EXISTS simplexe;
CREATE DATABASE IF NOT EXISTS simplexe;
USE simplexe;

CREATE TABLE problemes (
    id                  INT PRIMARY KEY AUTO_INCREMENT,
    typeOptimisation    VARCHAR(3) NOT NULL, -- MAX ou MIN
    nbVariables         INT NOT NULL,
    nbContraintes       INT NOT NULL,
    dateCreation        DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- =========================
-- FONCTION OBJECTIF
-- =========================
CREATE TABLE fonctionObjectif (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    idProbleme      INT NOT NULL,
    indiceVariable  INT NOT NULL,
    coefficient     DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idProbleme) REFERENCES problemes(id)
);

-- =========================
-- CONTRAINTES
-- =========================
CREATE TABLE contraintes (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    idProbleme      INT NOT NULL,
    typeContrainte  VARCHAR(2) NOT NULL, -- <=, >=, =
    secondMembre    DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idProbleme) REFERENCES problemes(id)
);

-- =========================
-- COEFFICIENTS CONTRAINTES
-- =========================
CREATE TABLE coefficientsContraintes (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    idContrainte    INT NOT NULL,
    indiceVariable  INT NOT NULL,
    coefficient     DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idContrainte) REFERENCES contraintes(id)
);

-- =========================
-- PHASES
-- =========================
CREATE TABLE phases (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    idProbleme      INT NOT NULL,
    numeroPhase     INT NOT NULL,
    FOREIGN KEY (idProbleme) REFERENCES problemes(id)
);

-- =========================
-- TABLEAUX SIMPLEXE
-- =========================
CREATE TABLE tableauxSimplexe (
    id                  INT PRIMARY KEY AUTO_INCREMENT,
    idPhase             INT NOT NULL,
    numeroIteration     INT NOT NULL,
    variableEntrante    VARCHAR(20),
    variableSortante    VARCHAR(20),
    pivot               DECIMAL(10,2),
    valeurZ             DECIMAL(10,2),
    FOREIGN KEY (idPhase) REFERENCES phases(id)
);

-- =========================
-- CELLULES TABLEAU
-- =========================
CREATE TABLE cellulesTableau (
    id                  INT PRIMARY KEY AUTO_INCREMENT,
    idTableauSimplexe   INT NOT NULL,
    ligne               INT NOT NULL,
    colonne             INT NOT NULL,
    variableBase        VARCHAR(20),
    nomVariable         VARCHAR(20),
    valeur              DECIMAL(10,2),
    FOREIGN KEY (idTableauSimplexe) REFERENCES tableauxSimplexe(id)
);

-- =========================
-- SOLUTIONS VARIABLES
-- =========================
CREATE TABLE solutionsVariables (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    idProbleme      INT NOT NULL,
    nomVariable     VARCHAR(20) NOT NULL,
    valeur          DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idProbleme) REFERENCES problemes(id)
);

-- =========================
-- SOLUTION OPTIMALE
-- =========================
CREATE TABLE solutionOptimale (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    idProbleme      INT NOT NULL,
    valeurObjectif  DECIMAL(10,2),
    statut          VARCHAR(222) NOT NULL, -- OPTIMAL, NON_BORNE, IRREALISABLE, MULTIPLE
    FOREIGN KEY (idProbleme) REFERENCES problemes(id)
);