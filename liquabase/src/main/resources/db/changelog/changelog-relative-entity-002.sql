--liquibase formatted sql

--changeset Umesh:2
CREATE TABLE RelativeDetails(
    id INT PRIMARY KEY AUTO_INCREMENT,
    firstName VARCHAR(100) NOT NULL ,
    lastName VARCHAR(100) NOT NULL ,
    mobNo VARCHAR(10) UNIQUE ,
    emailId VARCHAR(255) UNIQUE ,
    relationName VARCHAR(100) NOT NULL ,
    CONSTRAINT chk_relativedetails_mobno CHECK (REGEXP_LIKE(mobNo, '^[1-9][0-9]{9}$')),
    CONSTRAINT chk_relativedetails_email CHECK (REGEXP_LIKE(emailId, '^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}$'))
);
--rollback DROP TABLE RelativeDetails;

--changeset Umesh:3
ALTER TABLE RelativeDetails
    ADD COLUMN userId INT NOT NULL,
    ADD CONSTRAINT fk_relativedetails_userid FOREIGN KEY (userId) REFERENCES USERDETAILS(id);
--rollback ALTER TABLE RelativeDetails DROP FOREIGN KEY fk_relativedetails_userid, DROP COLUMN userId;

