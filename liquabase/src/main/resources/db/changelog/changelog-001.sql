--liquibase formatted sql

-- changeset umesh:1
CREATE TABLE USERDETAILS (
    id INT PRIMARY KEY AUTO_INCREMENT,
    firstName VARCHAR(100) NOT NULL,
    lastName VARCHAR(100) NOT NULL,
    mobNo VARCHAR(10) UNIQUE,
    emailId VARCHAR(255) UNIQUE,
    alertTime BIGINT NOT NULL,
    CONSTRAINT chk_userdetails_mobno CHECK (REGEXP_LIKE(mobNo, '^[1-9][0-9]{9}$')),
    CONSTRAINT chk_userdetails_email CHECK (REGEXP_LIKE(emailId, '^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}$'))
);
-- rollback DROP TABLE USERDETAILS