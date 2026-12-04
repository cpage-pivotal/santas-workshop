CREATE TABLE child (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    city     VARCHAR(100) NOT NULL,
    standing VARCHAR(10)  NOT NULL
);

CREATE TABLE toy (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    category VARCHAR(50)  NOT NULL,
    stock    INT          NOT NULL
);

CREATE TABLE wish (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    child_id BIGINT      NOT NULL REFERENCES child (id),
    toy_id   BIGINT      NOT NULL REFERENCES toy (id),
    status   VARCHAR(20) NOT NULL
);
